package com.crophealth.service;

import com.crophealth.model.AnalysisResult.ImageFeatures;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import javax.imageio.ImageIO;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.UUID;

/**
 * Service for processing and analyzing leaf images.
 * Extracts color histograms, texture patterns, and other features
 * used for disease detection.
 * 
 * @author Bindushree G
 */
@Service
public class ImageProcessingService {

    private static final int TARGET_WIDTH = 256;
    private static final int TARGET_HEIGHT = 256;
    private static final int HISTOGRAM_BINS = 16;

    /**
     * Saves uploaded image and returns the file path.
     */
    public String saveImage(MultipartFile file, String uploadDir) throws IOException {
        Path uploadPath = Paths.get(uploadDir);
        if (!Files.exists(uploadPath)) {
            Files.createDirectories(uploadPath);
        }

        String filename = UUID.randomUUID().toString() + "_" + file.getOriginalFilename();
        Path filePath = uploadPath.resolve(filename);
        Files.copy(file.getInputStream(), filePath);

        return filePath.toString();
    }

    /**
     * Extracts image features for disease detection analysis.
     */
    public ImageFeatures extractFeatures(MultipartFile file) throws IOException {
        BufferedImage originalImage = ImageIO.read(file.getInputStream());
        BufferedImage resizedImage = resizeImage(originalImage, TARGET_WIDTH, TARGET_HEIGHT);

        double[] colorHistogram = computeColorHistogram(resizedImage);
        double[] hsvAverages = computeHSVAverages(resizedImage);
        double[] textureFeatures = computeTextureFeatures(resizedImage);
        int affectedArea = estimateAffectedArea(resizedImage);

        return ImageFeatures.builder()
                .colorHistogram(colorHistogram)
                .averageHue(hsvAverages[0])
                .averageSaturation(hsvAverages[1])
                .averageBrightness(hsvAverages[2])
                .textureContrast(textureFeatures[0])
                .textureEnergy(textureFeatures[1])
                .affectedAreaPercentage(affectedArea)
                .build();
    }

    /**
     * Resizes image to standard dimensions for consistent analysis.
     */
    private BufferedImage resizeImage(BufferedImage original, int width, int height) {
        BufferedImage resized = new BufferedImage(width, height, BufferedImage.TYPE_INT_RGB);
        Graphics2D g2d = resized.createGraphics();
        g2d.setRenderingHint(RenderingHints.KEY_INTERPOLATION, RenderingHints.VALUE_INTERPOLATION_BILINEAR);
        g2d.drawImage(original, 0, 0, width, height, null);
        g2d.dispose();
        return resized;
    }

    /**
     * Computes color histogram from image.
     * Divides color space into bins and counts pixel distribution.
     */
    private double[] computeColorHistogram(BufferedImage image) {
        double[] histogram = new double[HISTOGRAM_BINS * 3]; // RGB channels
        int totalPixels = image.getWidth() * image.getHeight();

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color color = new Color(image.getRGB(x, y));
                
                int rBin = (color.getRed() * HISTOGRAM_BINS) / 256;
                int gBin = (color.getGreen() * HISTOGRAM_BINS) / 256;
                int bBin = (color.getBlue() * HISTOGRAM_BINS) / 256;

                histogram[rBin]++;
                histogram[HISTOGRAM_BINS + gBin]++;
                histogram[HISTOGRAM_BINS * 2 + bBin]++;
            }
        }

        // Normalize histogram
        for (int i = 0; i < histogram.length; i++) {
            histogram[i] /= totalPixels;
        }

        return histogram;
    }

    /**
     * Computes average HSV (Hue, Saturation, Value/Brightness) values.
     * These are key indicators for disease detection.
     */
    private double[] computeHSVAverages(BufferedImage image) {
        double totalHue = 0, totalSaturation = 0, totalBrightness = 0;
        int pixelCount = 0;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color color = new Color(image.getRGB(x, y));
                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

                totalHue += hsb[0] * 360; // Convert to degrees
                totalSaturation += hsb[1] * 100; // Convert to percentage
                totalBrightness += hsb[2] * 100;
                pixelCount++;
            }
        }

        return new double[]{
                totalHue / pixelCount,
                totalSaturation / pixelCount,
                totalBrightness / pixelCount
        };
    }

    /**
     * Computes texture features using statistical measures.
     * Analyzes local pixel variations to detect texture patterns.
     */
    private double[] computeTextureFeatures(BufferedImage image) {
        double contrast = 0;
        double energy = 0;
        int count = 0;

        for (int y = 1; y < image.getHeight() - 1; y++) {
            for (int x = 1; x < image.getWidth() - 1; x++) {
                int centerGray = getGrayscale(image.getRGB(x, y));
                
                // Compute local contrast using neighboring pixels
                int[] neighbors = {
                        getGrayscale(image.getRGB(x - 1, y)),
                        getGrayscale(image.getRGB(x + 1, y)),
                        getGrayscale(image.getRGB(x, y - 1)),
                        getGrayscale(image.getRGB(x, y + 1))
                };

                double localVariance = 0;
                for (int neighbor : neighbors) {
                    localVariance += Math.pow(centerGray - neighbor, 2);
                }
                contrast += localVariance / 4;
                energy += Math.pow(centerGray / 255.0, 2);
                count++;
            }
        }

        return new double[]{
                Math.sqrt(contrast / count), // Root mean square contrast
                energy / count // Average energy
        };
    }

    /**
     * Estimates percentage of affected (diseased) area in the leaf.
     * Identifies brown, yellow, or dark spots typical of diseases.
     */
    private int estimateAffectedArea(BufferedImage image) {
        int affectedPixels = 0;
        int totalLeafPixels = 0;

        for (int y = 0; y < image.getHeight(); y++) {
            for (int x = 0; x < image.getWidth(); x++) {
                Color color = new Color(image.getRGB(x, y));
                float[] hsb = Color.RGBtoHSB(color.getRed(), color.getGreen(), color.getBlue(), null);

                // Check if pixel is part of leaf (green-ish or brown-ish, not background)
                boolean isLeaf = hsb[1] > 0.15 && hsb[2] > 0.1 && hsb[2] < 0.95;
                
                if (isLeaf) {
                    totalLeafPixels++;
                    
                    // Check for disease indicators:
                    // - Brown/yellow spots (hue 20-60 degrees)
                    // - Dark spots (low brightness)
                    // - Unusual saturation patterns
                    float hueDegrees = hsb[0] * 360;
                    boolean isBrownYellow = hueDegrees >= 20 && hueDegrees <= 60;
                    boolean isDarkSpot = hsb[2] < 0.3;
                    boolean isHighSaturationAnomaly = hsb[1] > 0.7 && !isHealthyGreen(hueDegrees);

                    if (isBrownYellow || isDarkSpot || isHighSaturationAnomaly) {
                        affectedPixels++;
                    }
                }
            }
        }

        if (totalLeafPixels == 0) return 0;
        return (int) ((affectedPixels * 100.0) / totalLeafPixels);
    }

    /**
     * Checks if hue represents healthy green color.
     */
    private boolean isHealthyGreen(float hueDegrees) {
        return hueDegrees >= 80 && hueDegrees <= 150;
    }

    /**
     * Converts RGB to grayscale value.
     */
    private int getGrayscale(int rgb) {
        Color color = new Color(rgb);
        return (int) (0.299 * color.getRed() + 0.587 * color.getGreen() + 0.114 * color.getBlue());
    }
}

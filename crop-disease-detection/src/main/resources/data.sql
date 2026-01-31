-- Crop Disease Detection System - Initial Data
-- Author: Bindushree G

-- Create table if not exists
CREATE TABLE IF NOT EXISTS diseases (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    crop_type VARCHAR(50),
    symptoms TEXT,
    treatment TEXT,
    prevention TEXT
);

-- Create analysis records table
CREATE TABLE IF NOT EXISTS analysis_records (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    image_name VARCHAR(255),
    detected_disease VARCHAR(100),
    confidence_score DOUBLE,
    analysis_date TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Insert sample diseases (only if table is empty)
INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Bacterial Blight', 'Rice', 
'Water-soaked lesions on leaves that turn yellow to white. Lesions may ooze bacterial fluid in humid conditions. Leaves wilt and dry from the tips.',
'Apply copper-based bactericides. Remove and destroy infected plant parts. Use disease-free seeds for next season.',
'Use resistant varieties. Avoid excessive nitrogen fertilization. Ensure proper drainage in fields.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Bacterial Blight');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Leaf Rust', 'Wheat',
'Orange-brown pustules on leaf surfaces. Pustules release powdery spores when touched. Severe infection causes leaves to turn yellow and die.',
'Apply fungicides like propiconazole or tebuconazole. Remove volunteer wheat plants. Ensure good air circulation.',
'Plant rust-resistant varieties. Avoid late planting. Monitor fields regularly for early detection.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Leaf Rust');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Early Blight', 'Tomato',
'Dark brown spots with concentric rings (target-like appearance) on older leaves. Spots may merge and cause leaf drop. Can also affect stems and fruit.',
'Apply fungicides containing chlorothalonil or mancozeb. Remove infected leaves. Improve air circulation around plants.',
'Use certified disease-free seeds. Practice crop rotation. Mulch around plants to prevent soil splash.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Early Blight');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Late Blight', 'Potato',
'Water-soaked spots on leaves that turn brown to black. White fuzzy growth on leaf undersides in humid weather. Rapid plant death in severe cases.',
'Apply fungicides immediately when detected. Destroy all infected plant material. Avoid overhead irrigation.',
'Plant certified seed potatoes. Avoid planting in low areas. Ensure adequate spacing between plants.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Late Blight');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Leaf Spot', 'Cotton',
'Small, round brown spots on leaves. Spots may have yellow halos. Severe infection causes premature leaf drop.',
'Apply copper-based fungicides. Remove plant debris after harvest. Rotate crops annually.',
'Use disease-resistant varieties. Avoid overhead watering. Maintain proper plant spacing.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Leaf Spot');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Powdery Mildew', 'Grapes',
'White powdery coating on leaves, shoots, and fruit. Leaves may curl and become distorted. Fruit may crack and become susceptible to other infections.',
'Apply sulfur-based fungicides. Prune for better air circulation. Remove heavily infected parts.',
'Plant resistant varieties. Ensure good sunlight exposure. Avoid excessive nitrogen fertilization.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Powdery Mildew');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Downy Mildew', 'Cucumber',
'Yellow angular spots on upper leaf surface. Grayish-purple fuzzy growth on leaf undersides. Leaves turn brown and die.',
'Apply fungicides like metalaxyl. Remove infected leaves. Improve air circulation in greenhouse.',
'Use resistant varieties. Avoid overhead irrigation. Maintain proper plant spacing.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Downy Mildew');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Anthracnose', 'Mango',
'Dark sunken spots on fruit, leaves, and flowers. Spots may have pink spore masses in humid conditions. Fruit rot during ripening.',
'Apply copper fungicides before flowering. Prune infected branches. Hot water treatment for harvested fruit.',
'Use disease-free planting material. Proper orchard sanitation. Harvest fruit at proper maturity.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Anthracnose');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Bacterial Leaf Streak', 'Maize',
'Long narrow brown streaks between leaf veins. Streaks may merge and cause large dead areas. Leaves appear scorched.',
'No effective chemical control. Remove infected plants. Use disease-free seeds.',
'Plant resistant hybrids. Avoid overhead irrigation. Control insect vectors.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Bacterial Leaf Streak');

INSERT INTO diseases (name, crop_type, symptoms, treatment, prevention) 
SELECT 'Healthy Leaf', 'All Crops',
'Vibrant green color throughout the leaf. No spots, lesions, or discoloration. Proper shape and size for the crop variety.',
'No treatment needed. Continue with regular care and maintenance. Monitor regularly for any changes.',
'Maintain proper nutrition. Ensure adequate watering. Practice good field hygiene.'
WHERE NOT EXISTS (SELECT 1 FROM diseases WHERE name = 'Healthy Leaf');

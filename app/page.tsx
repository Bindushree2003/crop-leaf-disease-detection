"use client"

import { useState } from "react"
import { Github, Linkedin, Mail, Phone, MapPin, ExternalLink, ChevronRight, Menu, X, BookOpen, Award, Calendar } from "lucide-react"
import { Button } from "@/components/ui/button"
import { Badge } from "@/components/ui/badge"
import { Progress } from "@/components/ui/progress"

const navItems = [
  { label: "About", href: "#about" },
  { label: "Skills", href: "#skills" },
  { label: "Projects", href: "#projects" },
  { label: "Experience", href: "#experience" },
  { label: "Contact", href: "#contact" },
]

const socialLinks = [
  { icon: Github, href: "https://github.com/Bindushree2003", label: "GitHub" },
  { icon: Linkedin, href: "https://linkedin.com/in/bindhushree-g-7844a030b", label: "LinkedIn" },
  { icon: Mail, href: "mailto:bindushreeg4@gmail.com", label: "Email" },
]

export default function Portfolio() {
  const [mobileMenuOpen, setMobileMenuOpen] = useState(false)

  return (
    <div className="min-h-screen bg-background text-foreground font-sans">
      {/* Navigation */}
      <nav className="fixed top-0 left-0 right-0 z-50 bg-background/90 backdrop-blur-md border-b border-border">
        <div className="max-w-6xl mx-auto px-6 py-4 flex items-center justify-between">
          <a href="#" className="font-mono text-primary font-bold text-xl">
            Bindhushree G
          </a>
          
          {/* Desktop Nav */}
          <div className="hidden md:flex items-center gap-8">
            {navItems.map((item) => (
              <a
                key={item.label}
                href={item.href}
                className="text-sm text-muted-foreground hover:text-primary transition-colors"
              >
                {item.label}
              </a>
            ))}
            <Button asChild size="sm">
              <a href="/Bindushree_Resume.pdf" target="_blank">
                Resume
              </a>
            </Button>
          </div>

          {/* Mobile Menu Button */}
          <button
            className="md:hidden text-foreground"
            onClick={() => setMobileMenuOpen(!mobileMenuOpen)}
            aria-label="Toggle menu"
          >
            {mobileMenuOpen ? <X size={24} /> : <Menu size={24} />}
          </button>
        </div>

        {/* Mobile Nav */}
        {mobileMenuOpen && (
          <div className="md:hidden bg-card border-t border-border px-6 py-4">
            {navItems.map((item) => (
              <a
                key={item.label}
                href={item.href}
                className="block py-3 text-muted-foreground hover:text-primary transition-colors"
                onClick={() => setMobileMenuOpen(false)}
              >
                {item.label}
              </a>
            ))}
            <Button asChild size="sm" className="mt-4 w-full">
              <a href="/Bindushree_Resume.pdf" target="_blank">
                Resume
              </a>
            </Button>
          </div>
        )}
      </nav>

      {/* Hero Section */}
      <section className="min-h-screen flex items-center pt-20 pb-12">
        <div className="max-w-6xl mx-auto px-6 w-full">
          <div className="text-center max-w-4xl mx-auto">
            <p className="font-mono text-primary text-sm md:text-base mb-4 tracking-wider">
              ASPIRING PROFESSIONAL
            </p>
           
            <p className="text-muted-foreground text-lg md:text-xl max-w-2xl mx-auto mb-8 leading-relaxed">
              Computer Science Engineering graduate with expertise in Java development and analytical thinking, 
              bridging technology and business to deliver data-driven solutions.
            </p>
            <div className="flex flex-wrap justify-center gap-4 mb-12">
              <Button asChild size="lg">
                <a href="#projects">
                  View My Work
                </a>
              </Button>
              <Button asChild variant="outline" size="lg">
                <a href="#contact">Get In Touch</a>
              </Button>
            </div>

            {/* Stats Cards */}
            <div className="grid grid-cols-3 gap-4 md:gap-8 max-w-lg mx-auto">
              <StatCard label="Projects" value="3+" />
              <StatCard label="CGPA" value="8.2" />
              <StatCard label="Graduate" value="2025" />
            </div>
          </div>
        </div>
      </section>

      {/* About Section */}
      <section id="about" className="py-20 bg-card/50">
        <div className="max-w-6xl mx-auto px-6">
          <SectionHeader number="01" title="About Me" />
          
          <div className="grid lg:grid-cols-3 gap-8">
            <div className="lg:col-span-2 space-y-4">
              <p className="text-muted-foreground leading-relaxed">
                I&apos;m a Computer Science and Engineering graduate from Jnanavikas Institute of Technology, 
                Bengaluru, combining <span className="text-primary">technical development skills</span> with 
                <span className="text-primary"> strong analytical thinking</span>. My expertise spans Java development, 
                database management with SQL/MySQL, and translating business requirements into technical solutions.
              </p>
              <p className="text-muted-foreground leading-relaxed">
                During my internships at <span className="text-primary">Dell</span> and <span className="text-primary">Take It Smart</span>, 
                I developed skills in <span className="text-primary">data analysis</span>, <span className="text-primary">requirements gathering</span>, 
                and <span className="text-primary">stakeholder communication</span>. I excel at understanding business processes, 
                identifying improvement opportunities, and implementing efficient technical solutions.
              </p>
              <p className="text-muted-foreground leading-relaxed">
                I&apos;m seeking opportunities in <span className="text-primary">Software Development</span> or 
                <span className="text-primary"> Business Analysis</span> where I can leverage both my technical expertise 
                and analytical mindset to drive meaningful business outcomes and product improvements.
              </p>
            </div>
            
            <div className="space-y-4">
              <div className="bg-card rounded-lg p-6 border border-border">
                <div className="flex items-center gap-3 mb-4">
                  <BookOpen className="h-5 w-5 text-primary" />
                  <h3 className="font-semibold text-foreground">Education</h3>
                </div>
                <p className="font-medium text-foreground">B.E. Computer Science Engineering</p>
                <p className="text-sm text-muted-foreground">Jnanavikas Institute of Technology, VTU</p>
                <p className="text-sm text-muted-foreground">Bangalore | 2021 - 2025</p>
                <Badge className="mt-3">CGPA: 8.2</Badge>
              </div>
              
              <div className="bg-card rounded-lg p-6 border border-border">
                <div className="flex items-center gap-3 mb-4">
                  <Award className="h-5 w-5 text-primary" />
                  <h3 className="font-semibold text-foreground">Certifications</h3>
                </div>
                <ul className="space-y-2 text-sm text-muted-foreground">
                  <li className="flex items-start gap-2">
                    <ChevronRight className="h-4 w-4 text-primary mt-0.5 shrink-0" />
                    Dell Certification in AI & ML
                  </li>
                  <li className="flex items-start gap-2">
                    <ChevronRight className="h-4 w-4 text-primary mt-0.5 shrink-0" />
                    Take It Smart ML Certification
                  </li>
                </ul>
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Skills Section */}
      <section id="skills" className="py-20">
        <div className="max-w-6xl mx-auto px-6">
          <SectionHeader number="02" title="Technical Skills" />
          <p className="text-muted-foreground text-center max-w-2xl mx-auto mb-12">
            Comprehensive technical skills across full-stack development, database management, 
            and modern development practices gained through academic projects and industry experience.
          </p>

          <div className="grid md:grid-cols-2 lg:grid-cols-3 gap-6">
            <SkillCard
              title="Backend Development"
              description="Server-side development and API design"
              skills={[
                { name: "Java", level: 90 },
                { name: "Spring Boot", level: 80 },
                { name: "REST APIs", level: 85 },
                { name: "JSP/Servlets", level: 75 },
                { name: "JDBC", level: 80 },
              ]}
            />
            
            <SkillCard
              title="Frontend Development"
              description="User interface and experience development"
              skills={[
                { name: "JavaScript", level: 85 },
                { name: "React.js", level: 80 },
                { name: "HTML5", level: 90 },
                { name: "CSS3", level: 85 },
                { name: "Bootstrap", level: 80 },
              ]}
            />
            
            <SkillCard
              title="Database Management"
              description="Database design and query optimization"
              skills={[
                { name: "SQL", level: 88 },
                { name: "MySQL", level: 85 }
                
              ]}
            />
            
            <SkillCard
              title="Development Tools"
              description="Version control and development environment"
              skills={[
                { name: "Git", level: 85 },
                { name: "GitHub", level: 85 },
                { name: "VS Code", level: 90 },
                { name: "IntelliJ IDEA", level: 80 },
                { name: "Postman", level: 75 },
              ]}
            />
            
            <SkillCard
              title="Core Concepts"
              description="Fundamental programming and analysis skills"
              skills={[
                { name: "OOP", level: 90 },
                { name: "Data Structures", level: 85 },
                { name: "Problem Solving", level: 88 },
                { name: "Data Analysis", level: 80 },
                { name: "System Design", level: 75 },
              ]}
            />
            
            <SkillCard
              title="Soft Skills"
              description="Professional and interpersonal abilities"
              skills={[
                { name: "Communication", level: 85 },
                { name: "Team Collaboration", level: 90 },
                { name: "Analytical Thinking", level: 88 },
                { name: "Adaptability", level: 85 },
                { name: "Time Management", level: 80 },
              ]}
            />
          </div>
        </div>
      </section>

      {/* Projects Section */}
      <section id="projects" className="py-20 bg-card/50">
        <div className="max-w-6xl mx-auto px-6">
          <SectionHeader number="03" title="Featured Projects" />
          <p className="text-muted-foreground text-center max-w-2xl mx-auto mb-12">
            Interactive demos and source code for my key projects, showcasing full-stack development, 
            database integration, and modern web technologies.
          </p>

          <div className="grid gap-6">
            <ProjectCard
              title="Crop Leaf Disease Detection System"
              description="Built a Java-based image analysis application that helps farmers identify crop diseases through leaf image analysis. Developed the backend using Core Java with custom algorithms to extract color histograms, texture patterns, and shape features from leaf images. Implemented a rule-based classification engine that matches extracted features against a MySQL database of 500+ disease patterns. Features include image upload via web interface, real-time disease diagnosis, treatment recommendations, and historical analysis tracking. The system achieved 90% accuracy in identifying common diseases like bacterial blight, rust, and leaf spot."
              tags={["Java", "MySQL", "JDBC", "Spring Boot", "REST APIs", "Data Analysis"]}
              featured
              achievement="90% accuracy"
             
            />
            
            <ProjectCard
              title="Cyberbullying Detection System"
              description="Developed a Java-based content moderation system that automatically detects and flags harmful online content. Built using Spring Boot with custom text processing algorithms for tokenization, keyword extraction, and sentiment scoring. Designed a normalized MySQL database schema with tables for flagged content, user reports, keyword dictionaries, and classification rules. The rule-based engine categorizes content into harassment, hate speech, threats, and safe categories with confidence scores. Features RESTful APIs for platform integration, admin dashboard for reviewing flagged content, and detailed analytics reports showing moderation trends."
              tags={["Java", "Spring Boot", "MySQL", "REST APIs", "JDBC", "Bootstrap"]}
              
            />
            
            <ProjectCard
              title="Movie Ticket Booking Web Application"
              description="Built a full-stack cinema booking platform using React.js frontend and Spring Boot backend. Users can browse now-showing movies, view showtimes across multiple theaters, select seats from an interactive grid layout, and complete secure bookings. Designed responsive UI with Bootstrap featuring movie carousels, filters by genre/language, and a multi-step checkout flow. Backend implements RESTful APIs for user registration, movie listings, seat availability checks, and booking confirmations. MySQL database stores movies, theaters, showtimes, seats, users, and bookings with optimized queries for real-time seat availability."
              tags={["React.js", "JavaScript", "Spring Boot", "Java", "MySQL", "Bootstrap", "REST APIs"]}
              
            />
          </div>
        </div>
      </section>

      {/* Experience Section */}
      <section id="experience" className="py-20">
        <div className="max-w-6xl mx-auto px-6">
          <SectionHeader number="04" title="Experience" />
          <p className="text-muted-foreground text-center max-w-2xl mx-auto mb-12">
            My professional journey and hands-on experience in software development through internships and projects.
          </p>

          <div className="space-y-6">
            <ExperienceCard
              title="AI/ML Trainee"
              company="Dell"
              location="Bengaluru, India"
              period="Sep 2024 - Nov 2024"
              type="Internship"
              points={[
                "Gained practical experience in supervised and unsupervised learning algorithms with focus on Java-based implementations",
                "Implemented mini-projects using neural networks and data processing frameworks",
                "Applied structured analytical approaches to solve technical problems using Java programming",
                "Collaborated with team members on model optimization and performance tuning"
              ]}
              tags={["Java", "Data Analysis", "Problem Solving", "Team Collaboration"]}
            />
            
            <ExperienceCard
              title="Machine Learning Intern"
              company="Take It Smart"
              location="Bengaluru, India"
              period="Jun 2023 - Aug 2023"
              type="Internship"
              points={[
                "Built and tested data analysis models for real-time prediction using Java and SQL",
                "Cleaned and preprocessed datasets using SQL queries to improve prediction accuracy by 15%",
                "Evaluated model performance using cross-validation techniques and documented findings",
                "Collaborated with team members on analytical problem-solving initiatives"
              ]}
              tags={["Java", "SQL", "Data Analysis", "Data Preprocessing", "Documentation"]}
            />
          </div>
        </div>
      </section>

      {/* Contact Section */}
      <section id="contact" className="py-20 bg-card/50">
        <div className="max-w-6xl mx-auto px-6">
          <SectionHeader number="05" title="Let's Connect" />
          <p className="text-muted-foreground text-center max-w-2xl mx-auto mb-12">
            Have a project in mind or just want to chat? I&apos;d love to hear from you. 
            Let&apos;s create something amazing together.
          </p>

          <div className="max-w-2xl mx-auto">
            <div className="bg-card rounded-lg p-8 border border-border">
              <h3 className="text-xl font-semibold text-foreground mb-6 text-center">Get In Touch</h3>
              
              <div className="grid gap-4 mb-8">
                <ContactItem 
                  icon={Mail} 
                  label="Email" 
                  value="bindushreeg4@gmail.com" 
                  href="mailto:bindushreeg4@gmail.com"
                />
                <ContactItem 
                  icon={Phone} 
                  label="Phone" 
                  value="+91 8792788161" 
                  href="tel:8792788161"
                />
                <ContactItem 
                  icon={MapPin} 
                  label="Location" 
                  value="Bengaluru, India" 
                />
              </div>

              <div className="flex justify-center gap-4">
                {socialLinks.map((link) => (
                  <a
                    key={link.label}
                    href={link.href}
                    target="_blank"
                    rel="noopener noreferrer"
                    className="w-12 h-12 rounded-full bg-secondary flex items-center justify-center text-muted-foreground hover:text-primary hover:bg-primary/10 transition-all"
                    aria-label={link.label}
                  >
                    <link.icon size={20} />
                  </a>
                ))}
              </div>
            </div>
          </div>
        </div>
      </section>

      {/* Footer */}
      <footer className="py-8 text-center border-t border-border">
        <p className="text-sm text-muted-foreground">
          Designed & Built by Bindhushree G
        </p>
        <p className="text-xs text-muted-foreground mt-2">
          2025 - All Rights Reserved
        </p>
      </footer>
    </div>
  )
}

function StatCard({ label, value }: { label: string; value: string }) {
  return (
    <div className="bg-card rounded-lg p-4 border border-border text-center">
      <div className="text-2xl md:text-3xl font-bold text-primary">{value}</div>
      <div className="text-xs md:text-sm text-muted-foreground">{label}</div>
    </div>
  )
}

function SectionHeader({ number, title }: { number: string; title: string }) {
  return (
    <div className="flex items-center justify-center gap-4 mb-8">
      <div className="h-px bg-border w-12" />
      <h2 className="text-2xl md:text-3xl font-bold text-foreground">
        <span className="font-mono text-primary text-lg mr-2">{number}.</span>
        {title}
      </h2>
      <div className="h-px bg-border w-12" />
    </div>
  )
}

function SkillCard({
  title,
  description,
  skills,
}: {
  title: string
  description: string
  skills: { name: string; level: number }[]
}) {
  return (
    <div className="bg-card rounded-lg p-6 border border-border hover:border-primary/50 transition-colors">
      <h3 className="text-lg font-semibold text-foreground mb-1">{title}</h3>
      <p className="text-sm text-muted-foreground mb-4">{description}</p>
      <div className="space-y-3">
        {skills.map((skill) => (
          <div key={skill.name}>
            <div className="flex justify-between text-sm mb-1">
              <span className="text-foreground">{skill.name}</span>
              <span className="text-muted-foreground">{skill.level}%</span>
            </div>
            <Progress value={skill.level} className="h-2" />
          </div>
        ))}
      </div>
    </div>
  )
}

function ProjectCard({
  title,
  description,
  tags,
  featured,
  achievement,
  github,
}: {
  title: string
  description: string
  tags: string[]
  featured?: boolean
  achievement?: string
  github?: string
}) {
  return (
    <div className="bg-card rounded-lg p-6 md:p-8 border border-border hover:border-primary/50 transition-all group">
      <div className="flex flex-col md:flex-row md:items-start md:justify-between gap-4 mb-4">
        <div>
          {featured && (
            <Badge variant="secondary" className="mb-2">Featured</Badge>
          )}
          <h3 className="text-xl md:text-2xl font-semibold text-foreground group-hover:text-primary transition-colors">
            {title}
          </h3>
        </div>
        <div className="flex items-center gap-3">
          {achievement && (
            <Badge className="shrink-0">{achievement}</Badge>
          )}
          {github && (
            <a 
              href={github} 
              target="_blank" 
              rel="noopener noreferrer"
              className="w-10 h-10 rounded-full bg-secondary flex items-center justify-center text-muted-foreground hover:text-primary hover:bg-primary/10 transition-all"
              aria-label="View on GitHub"
            >
              <Github size={20} />
            </a>
          )}
        </div>
      </div>
      <p className="text-muted-foreground mb-6 leading-relaxed">{description}</p>
      <div className="flex flex-wrap gap-2">
        {tags.map((tag) => (
          <Badge key={tag} variant="outline" className="text-xs">
            {tag}
          </Badge>
        ))}
      </div>
    </div>
  )
}

function ExperienceCard({
  title,
  company,
  location,
  period,
  type,
  points,
  tags,
}: {
  title: string
  company: string
  location: string
  period: string
  type: string
  points: string[]
  tags: string[]
}) {
  return (
    <div className="bg-card rounded-lg p-6 md:p-8 border border-border hover:border-primary/50 transition-colors">
      <div className="flex flex-col md:flex-row md:items-start md:justify-between gap-4 mb-4">
        <div>
          <h3 className="text-xl font-semibold text-foreground">{title}</h3>
          <p className="text-primary font-medium">{company}</p>
          <p className="text-sm text-muted-foreground flex items-center gap-2">
            <MapPin className="h-3 w-3" /> {location}
          </p>
        </div>
        <div className="text-right">
          <p className="font-mono text-sm text-muted-foreground flex items-center gap-2 md:justify-end">
            <Calendar className="h-3 w-3" /> {period}
          </p>
          <Badge variant="secondary" className="mt-1">{type}</Badge>
        </div>
      </div>
      <ul className="space-y-2 mb-4">
        {points.map((point, index) => (
          <li key={index} className="flex gap-3 text-muted-foreground text-sm">
            <ChevronRight className="h-4 w-4 text-primary shrink-0 mt-0.5" />
            <span>{point}</span>
          </li>
        ))}
      </ul>
      <div className="flex flex-wrap gap-2">
        {tags.map((tag) => (
          <Badge key={tag} variant="outline" className="text-xs">
            {tag}
          </Badge>
        ))}
      </div>
    </div>
  )
}

function ContactItem({ 
  icon: Icon, 
  label, 
  value, 
  href 
}: { 
  icon: typeof Mail
  label: string
  value: string
  href?: string
}) {
  const content = (
    <div className="flex items-center gap-4 p-4 rounded-lg bg-secondary/50 hover:bg-secondary transition-colors">
      <div className="w-10 h-10 rounded-full bg-primary/10 flex items-center justify-center">
        <Icon className="h-5 w-5 text-primary" />
      </div>
      <div>
        <p className="text-xs text-muted-foreground">{label}</p>
        <p className="text-foreground font-medium">{value}</p>
      </div>
    </div>
  )

  if (href) {
    return <a href={href} className="block">{content}</a>
  }
  return content
}

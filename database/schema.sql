-- UniMatch Database Schema
-- AI-Powered University Shortlisting Dashboard
-- Run this script to set up the database

CREATE DATABASE IF NOT EXISTS unimatch_db;
USE unimatch_db;

-- Students table
CREATE TABLE IF NOT EXISTS students (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    email VARCHAR(150) NOT NULL UNIQUE,
    password VARCHAR(256) NOT NULL,
    gpa DOUBLE DEFAULT 0.0,
    gre_score INT DEFAULT 0,
    gmat_score INT DEFAULT 0,
    ielts_score DOUBLE DEFAULT 0.0,
    toefl_score INT DEFAULT 0,
    budget INT DEFAULT 0,
    preferred_country VARCHAR(50) DEFAULT '',
    preferred_course VARCHAR(100) DEFAULT '',
    work_experience INT DEFAULT 0,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Universities table
CREATE TABLE IF NOT EXISTS universities (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(200) NOT NULL,
    country VARCHAR(50) NOT NULL,
    city VARCHAR(100) NOT NULL,
    world_ranking INT DEFAULT 0,
    gpa_requirement DOUBLE DEFAULT 0.0,
    gre_requirement INT DEFAULT 0,
    ielts_requirement DOUBLE DEFAULT 0.0,
    toefl_requirement INT DEFAULT 0,
    tuition_fee INT DEFAULT 0,
    acceptance_rate DOUBLE DEFAULT 0.0,
    courses VARCHAR(500) DEFAULT '',
    scholarship_available BOOLEAN DEFAULT FALSE,
    description TEXT,
    image_url VARCHAR(300) DEFAULT ''
);

-- Shortlists table
CREATE TABLE IF NOT EXISTS shortlists (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    university_id INT NOT NULL,
    notes TEXT DEFAULT '',
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (university_id) REFERENCES universities(id) ON DELETE CASCADE,
    UNIQUE KEY unique_shortlist (student_id, university_id)
);

-- Match history table (for caching results)
CREATE TABLE IF NOT EXISTS match_history (
    id INT AUTO_INCREMENT PRIMARY KEY,
    student_id INT NOT NULL,
    university_id INT NOT NULL,
    overall_score DOUBLE DEFAULT 0.0,
    gpa_score DOUBLE DEFAULT 0.0,
    test_score DOUBLE DEFAULT 0.0,
    budget_score DOUBLE DEFAULT 0.0,
    preference_score DOUBLE DEFAULT 0.0,
    matched_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
    FOREIGN KEY (university_id) REFERENCES universities(id) ON DELETE CASCADE
);

-- =============================================
-- SEED DATA: 50+ Universities
-- =============================================

INSERT INTO universities (name, country, city, world_ranking, gpa_requirement, gre_requirement, ielts_requirement, toefl_requirement, tuition_fee, acceptance_rate, courses, scholarship_available, description, image_url) VALUES

-- United States
('Massachusetts Institute of Technology', 'USA', 'Cambridge', 1, 3.9, 330, 7.5, 110, 58240, 3.9, 'Computer Science,Artificial Intelligence,Data Science,Electrical Engineering,Mechanical Engineering', true, 'MIT is a world-renowned research university known for its cutting-edge programs in technology, engineering, and sciences.', ''),
('Stanford University', 'USA', 'Stanford', 2, 3.8, 328, 7.5, 109, 56169, 4.3, 'Computer Science,Business Analytics,Data Science,Machine Learning,Electrical Engineering', true, 'Stanford University is a leading research institution located in the heart of Silicon Valley.', ''),
('Harvard University', 'USA', 'Cambridge', 3, 3.9, 330, 7.5, 110, 54768, 3.4, 'Business Administration,Computer Science,Data Science,Law,Public Health', true, 'Harvard is the oldest university in the US and consistently ranks among the top universities globally.', ''),
('California Institute of Technology', 'USA', 'Pasadena', 6, 3.8, 328, 7.0, 105, 58479, 6.4, 'Computer Science,Physics,Mathematics,Electrical Engineering,Chemical Engineering', true, 'Caltech is a world-renowned science and engineering research institution.', ''),
('Carnegie Mellon University', 'USA', 'Pittsburgh', 22, 3.7, 325, 7.5, 105, 57560, 13.7, 'Computer Science,Artificial Intelligence,Robotics,Software Engineering,Data Science', true, 'CMU is globally recognized for its programs in computer science, robotics, and artificial intelligence.', ''),
('University of California Berkeley', 'USA', 'Berkeley', 8, 3.7, 320, 7.0, 100, 44066, 11.6, 'Computer Science,Data Science,Electrical Engineering,Business Analytics,Information Systems', true, 'UC Berkeley is a top public research university known for innovation and academic excellence.', ''),
('University of California Los Angeles', 'USA', 'Los Angeles', 13, 3.6, 315, 7.0, 100, 43012, 8.6, 'Computer Science,Data Science,Electrical Engineering,Information Technology,Statistics', true, 'UCLA is one of the most applied-to universities in the US with strong programs across disciplines.', ''),
('Columbia University', 'USA', 'New York', 11, 3.7, 325, 7.0, 105, 63530, 5.4, 'Computer Science,Data Science,Financial Engineering,Operations Research,Electrical Engineering', true, 'Columbia University is an Ivy League institution in the heart of New York City.', ''),
('University of Pennsylvania', 'USA', 'Philadelphia', 14, 3.7, 322, 7.0, 105, 60042, 7.4, 'Computer Science,Data Science,Business Analytics,Robotics,Biotechnology', true, 'UPenn is an Ivy League university known for interdisciplinary programs and research.', ''),
('New York University', 'USA', 'New York', 35, 3.5, 315, 7.0, 100, 56500, 12.8, 'Computer Science,Data Science,Information Systems,Cybersecurity,Game Development', false, 'NYU is a major global university with strong programs in technology, arts, and business.', ''),
('Georgia Institute of Technology', 'USA', 'Atlanta', 45, 3.5, 318, 6.5, 95, 33020, 17.3, 'Computer Science,Cybersecurity,Data Analytics,Electrical Engineering,Industrial Engineering', true, 'Georgia Tech is one of the top public research universities focused on technology and engineering.', ''),
('University of Michigan', 'USA', 'Ann Arbor', 23, 3.6, 318, 6.5, 100, 52266, 20.2, 'Computer Science,Data Science,Information Science,Electrical Engineering,Mechanical Engineering', true, 'The University of Michigan is a prestigious public university with top-ranked engineering programs.', ''),
('University of Illinois Urbana-Champaign', 'USA', 'Champaign', 46, 3.5, 315, 6.5, 96, 38710, 44.8, 'Computer Science,Data Science,Electrical Engineering,Information Sciences,Computer Engineering', true, 'UIUC is one of the top engineering schools in the US with an excellent CS department.', ''),
('University of Texas Austin', 'USA', 'Austin', 58, 3.5, 312, 6.5, 92, 40032, 29.0, 'Computer Science,Data Science,Information Technology,Electrical Engineering,Software Engineering', true, 'UT Austin is a flagship public university with strong programs in computing and engineering.', ''),
('Purdue University', 'USA', 'West Lafayette', 99, 3.3, 308, 6.5, 88, 31104, 53.4, 'Computer Science,Data Science,Cybersecurity,Electrical Engineering,Mechanical Engineering', true, 'Purdue is known for its rigorous engineering and technology programs at an affordable cost.', ''),
('Arizona State University', 'USA', 'Tempe', 185, 3.0, 300, 6.0, 80, 32101, 88.4, 'Computer Science,Information Technology,Software Engineering,Data Analytics,Cybersecurity', true, 'ASU is one of the largest public universities with innovative online and in-person programs.', ''),
('University of Southern California', 'USA', 'Los Angeles', 69, 3.5, 315, 7.0, 100, 62984, 12.4, 'Computer Science,Data Science,Game Development,Electrical Engineering,Computer Engineering', true, 'USC is a leading private research university in Los Angeles with strong industry connections.', ''),
('University of Washington', 'USA', 'Seattle', 29, 3.6, 318, 7.0, 100, 39906, 43.7, 'Computer Science,Data Science,Human-Computer Interaction,Electrical Engineering,Information Science', true, 'UW is a top public university located in the tech hub of Seattle.', ''),

-- United Kingdom
('University of Oxford', 'UK', 'Oxford', 4, 3.7, 0, 7.5, 110, 39010, 15.3, 'Computer Science,Data Science,Mathematics,Artificial Intelligence,Engineering Science', true, 'Oxford is one of the oldest and most prestigious universities in the world.', ''),
('University of Cambridge', 'UK', 'Cambridge', 5, 3.8, 0, 7.5, 110, 37293, 18.2, 'Computer Science,Data Science,Engineering,Mathematics,Information Engineering', true, 'Cambridge is a world-leading university renowned for academic excellence and groundbreaking research.', ''),
('Imperial College London', 'UK', 'London', 9, 3.6, 0, 7.0, 100, 38900, 11.1, 'Computer Science,Data Science,Artificial Intelligence,Electrical Engineering,Computing', true, 'Imperial College is a world top-10 university specializing in science, engineering, and technology.', ''),
('University College London', 'UK', 'London', 10, 3.5, 0, 7.0, 100, 35100, 30.5, 'Computer Science,Data Science,Information Security,Software Engineering,Machine Learning', true, 'UCL is one of the largest and most diverse universities in the UK.', ''),
('University of Edinburgh', 'UK', 'Edinburgh', 27, 3.4, 0, 6.5, 92, 31500, 37.2, 'Computer Science,Data Science,Artificial Intelligence,Informatics,Cybersecurity', true, 'Edinburgh is a Russell Group university with globally recognized informatics programs.', ''),
('University of Manchester', 'UK', 'Manchester', 32, 3.4, 0, 6.5, 90, 29500, 43.8, 'Computer Science,Data Science,Artificial Intelligence,Software Engineering,Cybersecurity', true, 'Manchester is a top UK university with a strong research focus in computing and engineering.', ''),
('Kings College London', 'UK', 'London', 37, 3.4, 0, 7.0, 96, 30800, 40.5, 'Computer Science,Data Science,Cybersecurity,Artificial Intelligence,Information Systems', false, 'KCL is a prestigious university in central London with strong links to industry.', ''),
('London School of Economics', 'UK', 'London', 56, 3.5, 0, 7.0, 100, 33000, 8.9, 'Data Science,Information Systems,Management Science,Business Analytics,Statistics', true, 'LSE is the world leading social science university with growing tech programs.', ''),
('University of Warwick', 'UK', 'Coventry', 64, 3.4, 0, 6.5, 92, 28700, 47.3, 'Computer Science,Data Science,Cybersecurity,Discrete Mathematics,Computer Systems Engineering', true, 'Warwick is a leading UK university known for strong industry connections.', ''),

-- Canada
('University of Toronto', 'Canada', 'Toronto', 18, 3.6, 315, 7.0, 100, 46510, 43.0, 'Computer Science,Data Science,Artificial Intelligence,Electrical Engineering,Information Systems', true, 'UofT is Canada top university with globally recognized computer science programs.', ''),
('University of British Columbia', 'Canada', 'Vancouver', 34, 3.5, 310, 6.5, 96, 40830, 46.2, 'Computer Science,Data Science,Electrical Engineering,Software Engineering,Bioinformatics', true, 'UBC is a leading Canadian university located in beautiful Vancouver.', ''),
('McGill University', 'Canada', 'Montreal', 30, 3.5, 310, 6.5, 92, 24840, 41.2, 'Computer Science,Data Science,Software Engineering,Electrical Engineering,Mathematics', true, 'McGill is one of Canada most prestigious universities with affordable tuition.', ''),
('University of Waterloo', 'Canada', 'Waterloo', 112, 3.5, 310, 6.5, 92, 35600, 52.6, 'Computer Science,Software Engineering,Data Science,Computer Engineering,Information Technology', true, 'Waterloo is famous for its co-op program and strong connections to the tech industry.', ''),
('University of Alberta', 'Canada', 'Edmonton', 110, 3.3, 305, 6.5, 90, 22500, 58.3, 'Computer Science,Data Science,Artificial Intelligence,Software Engineering,Electrical Engineering', true, 'UAlberta is a top Canadian university known for its AI research lab.', ''),
('Simon Fraser University', 'Canada', 'Vancouver', 298, 3.2, 300, 6.5, 88, 20100, 62.0, 'Computer Science,Data Science,Software Systems,Interactive Technology,Computing Science', true, 'SFU is a comprehensive university with strong computing programs near Vancouver.', ''),

-- Australia
('University of Melbourne', 'Australia', 'Melbourne', 14, 3.5, 310, 6.5, 96, 39200, 38.7, 'Computer Science,Data Science,Information Technology,Software Engineering,Cybersecurity', true, 'The University of Melbourne is Australia top-ranked university.', ''),
('Australian National University', 'Australia', 'Canberra', 30, 3.4, 305, 6.5, 92, 35800, 47.1, 'Computer Science,Data Science,Cybersecurity,Machine Learning,Information Technology', true, 'ANU is Australia national university with strong research programs in computing.', ''),
('University of Sydney', 'Australia', 'Sydney', 19, 3.4, 305, 6.5, 92, 40100, 37.4, 'Computer Science,Data Science,Software Engineering,Information Technology,Cybersecurity', true, 'USYD is a prestigious university with a beautiful campus in Sydney.', ''),
('University of New South Wales', 'Australia', 'Sydney', 24, 3.4, 305, 6.5, 92, 37500, 42.8, 'Computer Science,Data Science,Artificial Intelligence,Software Engineering,Bioinformatics', true, 'UNSW is a top Australian university with strong engineering and computing programs.', ''),
('Monash University', 'Australia', 'Melbourne', 42, 3.3, 300, 6.0, 88, 34200, 52.1, 'Computer Science,Data Science,Information Technology,Cybersecurity,Software Engineering', true, 'Monash is a leading Australian university with global campuses.', ''),
('University of Queensland', 'Australia', 'Brisbane', 43, 3.3, 300, 6.5, 90, 33100, 48.5, 'Computer Science,Data Science,Cybersecurity,Information Technology,Software Engineering', true, 'UQ is a top Australian university known for research and beautiful campus.', ''),

-- Germany
('Technical University of Munich', 'Germany', 'Munich', 37, 3.4, 310, 6.5, 92, 3200, 8.0, 'Computer Science,Data Science,Artificial Intelligence,Robotics,Electrical Engineering', true, 'TU Munich is Germany top technical university with almost free tuition.', ''),
('RWTH Aachen University', 'Germany', 'Aachen', 87, 3.3, 305, 6.0, 88, 2800, 15.0, 'Computer Science,Data Science,Software Engineering,Electrical Engineering,Mechanical Engineering', true, 'RWTH Aachen is one of Europe leading technical universities.', ''),
('Ludwig Maximilian University', 'Germany', 'Munich', 59, 3.3, 305, 6.0, 88, 2500, 20.0, 'Computer Science,Data Science,Statistics,Information Systems,Mathematics', true, 'LMU Munich is one of Germany oldest and most prestigious universities.', ''),
('Heidelberg University', 'Germany', 'Heidelberg', 49, 3.3, 300, 6.0, 85, 3000, 18.0, 'Computer Science,Data Science,Mathematics,Scientific Computing,Physics', true, 'Heidelberg is Germany oldest university with a strong reputation in sciences.', ''),
('Humboldt University of Berlin', 'Germany', 'Berlin', 117, 3.2, 300, 6.0, 85, 2600, 25.0, 'Computer Science,Data Science,Information Science,Mathematics,Statistics', true, 'Humboldt University is a leading research university in Germany capital.', ''),
('Technical University of Berlin', 'Germany', 'Berlin', 148, 3.2, 300, 6.0, 85, 2400, 30.0, 'Computer Science,Data Science,Software Engineering,Computer Engineering,Information Technology', true, 'TU Berlin is a research university known for engineering and technology.', ''),

-- Singapore
('National University of Singapore', 'Singapore', 'Singapore', 8, 3.6, 320, 7.0, 100, 38600, 4.5, 'Computer Science,Data Science,Artificial Intelligence,Information Systems,Cybersecurity', true, 'NUS is Asia top university with world-class computing programs.', ''),
('Nanyang Technological University', 'Singapore', 'Singapore', 15, 3.5, 315, 6.5, 96, 35200, 6.0, 'Computer Science,Data Science,Artificial Intelligence,Computer Engineering,Information Engineering', true, 'NTU is a top global university with cutting-edge research in technology.', ''),

-- Ireland
('Trinity College Dublin', 'Ireland', 'Dublin', 81, 3.3, 305, 6.5, 90, 25800, 35.0, 'Computer Science,Data Science,Intelligent Systems,Software Engineering,Information Systems', true, 'Trinity is Ireland oldest and most prestigious university.', ''),
('University College Dublin', 'Ireland', 'Dublin', 126, 3.2, 300, 6.5, 88, 23500, 42.0, 'Computer Science,Data Science,Software Engineering,Information Systems,Cybersecurity', true, 'UCD is Ireland largest university with strong tech industry connections.', ''),

-- Netherlands
('Delft University of Technology', 'Netherlands', 'Delft', 47, 3.4, 310, 6.5, 92, 18200, 25.0, 'Computer Science,Data Science,Artificial Intelligence,Computer Engineering,Embedded Systems', true, 'TU Delft is the Netherlands largest technical university.', ''),
('University of Amsterdam', 'Netherlands', 'Amsterdam', 53, 3.3, 305, 6.5, 90, 16400, 30.0, 'Computer Science,Data Science,Artificial Intelligence,Information Science,Logic', true, 'UvA is a leading European university in the vibrant city of Amsterdam.', '');

-- Indexes for faster queries
CREATE INDEX idx_universities_country ON universities(country);
CREATE INDEX idx_universities_ranking ON universities(world_ranking);
CREATE INDEX idx_universities_gpa ON universities(gpa_requirement);
CREATE INDEX idx_shortlists_student ON shortlists(student_id);
CREATE INDEX idx_match_history_student ON match_history(student_id);

SELECT 'UniMatch database setup complete! Inserted 50 universities.' AS status;

# UniMatch — AI-Powered University Shortlisting Dashboard

**UniMatch** is a full-stack Java web application designed to help students find their perfect university fit based on academic profiles, test scores, and budget preferences. It utilizes a custom-built AI Matching Engine employing Multi-Criteria Decision Analysis (MCDA) and Cosine Similarity, along with core Data Structures and Algorithms (DSA) for efficient processing.

This project was built explicitly to demonstrate technical proficiency, builder mindset, and ownership for the **Ambitio Technologies Software Development Intern** role.

## 🚀 Key Features

1. **AI-Powered Matching Engine**: Calculates a tailored "Match Score" using weighted factors (GPA, GRE/GMAT, Budget, Location) and vector cosine similarity.
2. **DSA Integration**:
   - **Max-Heap (Priority Queue)**: Finds Top-K matches in `O(n log k)` time.
   - **Merge Sort**: Multi-criteria result sorting in guaranteed `O(n log n)` time.
   - **Binary Search**: Efficiently filters universities by GPA bounds in `O(log n)` time.
   - **Trie**: Fast, autocomplete search for university names in `O(m)` time.
3. **Interactive Dashboard**: View recommendations, filter by country/course, sort by various metrics, and visualize score breakdowns.
4. **Smart Comparison**: Side-by-side comparison of up to 3 universities with visual Chart.js bar charts.
5. **Shortlist Management**: Save target universities and add personal application notes.
6. **Student Profile Management**: Dynamically updates match scores as academic details change.

## 💻 Tech Stack (Aligned with Ambitio JD)

- **Frontend**: HTML5, CSS3 (Vanilla + Custom Properties), JavaScript (Vanilla, Fetch API)
- **Backend Core**: Java 11, Servlets, JSP (JavaServer Pages), JSTL
- **Database**: MySQL 8.0, JDBC (Connection Pooling)
- **Build Tool**: Maven
- **Server**: Apache Tomcat 9+
- **External Libraries**: Chart.js (CDN), Google Fonts (Poppins), Gson (for JSON APIs)

## 🧠 DSA Implementations Explained

The project deliberately implements complex logic from scratch in the backend to showcase deep algorithmic understanding:

- `ScoringEngine.java`: Mathematical implementation of vector normalization and dot products for cosine similarity.
- `UniversityMatcher.java`: Custom `MaxHeap` class built over arrays to avoid sorting the entire university database just to find the top 50 matches. Custom `mergeSort` for stable, fast sorting.
- `TrieSearch.java`: A prefix tree built on server startup that provides instantaneous JSON responses for the frontend search bar, far faster than querying the SQL database with `LIKE '%...%'`.

## 🎨 UI/UX Design Approach

The UI was designed to look professional, clean, and functional—emulating the work of a highly skilled fresher rather than an overly complex, unmaintainable enterprise framework or a generic AI-generated template. It relies on standard CSS Grid/Flexbox, subtle box-shadows, and a cohesive color palette.

## 📄 License
This project is built for the Ambitio Technologies interview process.

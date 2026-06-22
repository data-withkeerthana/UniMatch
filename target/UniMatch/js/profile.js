/**
 * Profile page functionality: Form validation and completeness calculator
 */

document.addEventListener('DOMContentLoaded', () => {
    
    // Calculate profile completeness
    calculateCompleteness();

    // Recalculate on any input change
    const formInputs = document.querySelectorAll('.profile-form input, .profile-form select');
    formInputs.forEach(input => {
        input.addEventListener('change', calculateCompleteness);
        input.addEventListener('keyup', calculateCompleteness);
    });

    function calculateCompleteness() {
        // Fields to track for completeness
        const trackedFields = [
            'gpa', 'greScore', 'gmatScore', 'ieltsScore', 'toeflScore', 
            'budget', 'preferredCountry', 'preferredCourse', 'workExperience'
        ];
        
        let filledCount = 0;
        let totalCount = trackedFields.length;

        trackedFields.forEach(fieldId => {
            const el = document.getElementById(fieldId);
            if (el && el.value.trim() !== '' && el.value !== '0' && el.value !== '0.0') {
                filledCount++;
            }
        });

        // Always add 2 for name and email which are pre-filled
        filledCount += 2;
        totalCount += 2;

        const percentage = Math.round((filledCount / totalCount) * 100);
        
        // Update UI
        const progressBar = document.getElementById('profile-progress-bar');
        const progressText = document.getElementById('profile-progress-text');
        
        if (progressBar && progressText) {
            progressBar.style.width = percentage + '%';
            progressText.textContent = percentage + '% Complete';

            // Change color based on percentage
            if (percentage < 50) {
                progressBar.style.backgroundColor = 'var(--danger)';
            } else if (percentage < 80) {
                progressBar.style.backgroundColor = 'var(--warning)';
            } else {
                progressBar.style.backgroundColor = 'var(--success)';
            }
        }
    }

    // Form validation before submit
    const profileForm = document.getElementById('profile-form');
    if (profileForm) {
        profileForm.addEventListener('submit', function(e) {
            const gpa = document.getElementById('gpa').value;
            if (gpa && (gpa < 0 || gpa > 4.0)) {
                e.preventDefault();
                alert('GPA must be between 0.0 and 4.0');
            }
        });
    }
});

/**
 * Dashboard interactivity: Filtering, Shortlisting, and Charts
 * Author: Fresher Developer
 */

document.addEventListener('DOMContentLoaded', () => {
    
    // --- Shortlist Functionality ---
    const shortlistBtns = document.querySelectorAll('.btn-shortlist');
    
    shortlistBtns.forEach(btn => {
        btn.addEventListener('click', function(e) {
            e.preventDefault();
            const uniId = this.getAttribute('data-id');
            addToShortlist(uniId, this);
        });
    });

    function addToShortlist(uniId, buttonElement) {
        // Simple AJAX POST request
        fetch('shortlist', {
            method: 'POST',
            headers: {
                'Content-Type': 'application/x-www-form-urlencoded',
            },
            body: `action=add&universityId=${uniId}`
        })
        .then(response => response.json())
        .then(data => {
            if(data.success) {
                showToast(data.message, 'success');
                // Update button state visually
                buttonElement.textContent = '✓ Added';
                buttonElement.classList.remove('btn-secondary');
                buttonElement.classList.add('btn-success');
                buttonElement.disabled = true;
                
                // Update shortlist counter if it exists
                const countBadge = document.getElementById('shortlist-count');
                if(countBadge) {
                    countBadge.textContent = parseInt(countBadge.textContent) + 1;
                }
            } else {
                showToast(data.message, 'error');
            }
        })
        .catch(error => {
            console.error('Error:', error);
            showToast('Something went wrong!', 'error');
        });
    }

    // --- Compare Functionality ---
    const compareCheckboxes = document.querySelectorAll('.compare-checkbox');
    const compareBtn = document.getElementById('compare-btn');
    
    if (compareCheckboxes && compareBtn) {
        compareCheckboxes.forEach(cb => {
            cb.addEventListener('change', updateCompareButton);
        });

        compareBtn.addEventListener('click', function() {
            const selected = getSelectedUniversities();
            if (selected.length < 2) {
                showToast('Please select at least 2 universities to compare.', 'error');
                return;
            }
            if (selected.length > 3) {
                showToast('You can compare a maximum of 3 universities.', 'error');
                return;
            }
            
            // Navigate to compare page with selected IDs
            window.location.href = `compare?ids=${selected.join(',')}`;
        });
    }

    function updateCompareButton() {
        const count = getSelectedUniversities().length;
        if(count > 0) {
            compareBtn.style.display = 'inline-block';
            compareBtn.textContent = `Compare (${count})`;
        } else {
            compareBtn.style.display = 'none';
        }
    }

    function getSelectedUniversities() {
        const selected = [];
        document.querySelectorAll('.compare-checkbox:checked').forEach(cb => {
            selected.push(cb.value);
        });
        return selected;
    }

    // --- Simple Toast Notification ---
    function showToast(message, type) {
        // Create toast element
        const toast = document.createElement('div');
        toast.style.position = 'fixed';
        toast.style.bottom = '20px';
        toast.style.right = '20px';
        toast.style.padding = '15px 25px';
        toast.style.borderRadius = '8px';
        toast.style.color = 'white';
        toast.style.fontWeight = '500';
        toast.style.zIndex = '1000';
        toast.style.boxShadow = '0 4px 12px rgba(0,0,0,0.15)';
        toast.style.transition = 'opacity 0.3s ease';
        toast.textContent = message;

        if (type === 'success') {
            toast.style.backgroundColor = '#06d6a0'; // var(--success)
        } else {
            toast.style.backgroundColor = '#ef476f'; // var(--danger)
        }

        document.body.appendChild(toast);

        // Remove after 3 seconds
        setTimeout(() => {
            toast.style.opacity = '0';
            setTimeout(() => {
                document.body.removeChild(toast);
            }, 300);
        }, 3000);
    }
});

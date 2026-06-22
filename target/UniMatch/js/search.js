/**
 * Autocomplete Search functionality using Trie backend
 */

document.addEventListener('DOMContentLoaded', () => {
    
    const searchInput = document.getElementById('search-input');
    const searchResults = document.getElementById('search-results');
    
    if (!searchInput || !searchResults) return;

    let debounceTimer;

    searchInput.addEventListener('input', function() {
        const query = this.value.trim();
        
        clearTimeout(debounceTimer);
        
        if (query.length < 2) {
            searchResults.style.display = 'none';
            return;
        }

        // Debounce to prevent too many requests
        debounceTimer = setTimeout(() => {
            fetchSearchResults(query);
        }, 300);
    });

    // Hide dropdown when clicking outside
    document.addEventListener('click', function(e) {
        if (e.target !== searchInput && e.target !== searchResults) {
            searchResults.style.display = 'none';
        }
    });

    function fetchSearchResults(query) {
        fetch(`search?q=${encodeURIComponent(query)}`)
            .then(response => response.json())
            .then(data => {
                displayResults(data);
            })
            .catch(error => console.error('Error fetching search results:', error));
    }

    function displayResults(results) {
        searchResults.innerHTML = '';
        
        if (results.length === 0) {
            const noRes = document.createElement('div');
            noRes.className = 'search-item text-muted';
            noRes.textContent = 'No universities found';
            searchResults.appendChild(noRes);
        } else {
            // Limit to 5 results for dropdown
            const limit = Math.min(results.length, 5);
            for (let i = 0; i < limit; i++) {
                const uni = results[i];
                const div = document.createElement('div');
                div.className = 'search-item';
                div.innerHTML = `<strong>${uni.name}</strong> <small class="text-muted">${uni.city}, ${uni.country}</small>`;
                
                // When clicked, navigate to dashboard with search filter or scroll to it
                div.addEventListener('click', () => {
                    searchInput.value = uni.name;
                    searchResults.style.display = 'none';
                    // In a real app, this would filter the cards or go to details
                    // For now, we'll just submit the form if it exists
                    const searchForm = document.getElementById('filter-form');
                    if(searchForm) searchForm.submit();
                });
                
                searchResults.appendChild(div);
            }
        }
        
        searchResults.style.display = 'block';
        
        // Add basic styling dynamically if not in CSS
        searchResults.style.position = 'absolute';
        searchResults.style.top = '100%';
        searchResults.style.left = '0';
        searchResults.style.width = '100%';
        searchResults.style.backgroundColor = 'white';
        searchResults.style.border = '1px solid var(--border-color)';
        searchResults.style.borderRadius = 'var(--border-radius-sm)';
        searchResults.style.boxShadow = 'var(--box-shadow)';
        searchResults.style.zIndex = '1000';
        searchResults.style.marginTop = '5px';
        
        document.querySelectorAll('.search-item').forEach(item => {
            item.style.padding = '10px 15px';
            item.style.cursor = 'pointer';
            item.style.borderBottom = '1px solid var(--border-color)';
            item.addEventListener('mouseover', () => item.style.backgroundColor = 'var(--bg-main)');
            item.addEventListener('mouseout', () => item.style.backgroundColor = 'white');
        });
    }
});

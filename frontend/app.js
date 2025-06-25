const API_URL = "http://localhost:8080/api/jobs";
const form = document.getElementById('job-form');
const tableBody = document.getElementById('job-table-body');

// Fetch and render jobs on page load
document.addEventListener('DOMContentLoaded', fetchJobs);

// Submit new job
form.addEventListener('submit', function (e) {
  e.preventDefault();
  
  const jobTitle = document.getElementById('jobTitle').value.trim();
  const company = document.getElementById('company').value.trim();
  const status = document.getElementById('status').value;
  
  // Validation
  if (!jobTitle || !company) {
    alert('Please fill in all required fields');
    return;
  }
  
  // Create job object
  const job = {
    jobTitle: jobTitle,
    company: company,
    status: status
  };
  
  console.log("Submitting job:", job);
  
  // Disable form during submission
  const submitBtn = form.querySelector('button[type="submit"]');
  const originalText = submitBtn.textContent;
  submitBtn.disabled = true;
  submitBtn.textContent = 'Adding...';
  
  fetch(API_URL, {
    method: "POST",
    headers: {
      "Content-Type": "application/json"
    },
    body: JSON.stringify(job)
  })
    .then(res => {
      console.log("Response status:", res.status);
      if (!res.ok) {
        throw new Error(`HTTP error! status: ${res.status}`);
      }
      return res.json();
    })
    .then(newJob => {
      console.log("Job added successfully:", newJob);
      form.reset();
      addJobToTable(newJob);
      alert('Job added successfully!');
    })
    .catch(err => {
      console.error("Error adding job:", err);
      alert(`Failed to add job: ${err.message}`);
    })
    .finally(() => {
      // Re-enable form
      submitBtn.disabled = false;
      submitBtn.textContent = originalText;
    });
});

// Fetch all jobs from backend
function fetchJobs() {
  console.log("Fetching jobs from:", API_URL);
  
  fetch(API_URL)
    .then(res => {
      console.log("Fetch response status:", res.status);
      if (!res.ok) {
        throw new Error(`HTTP error! status: ${res.status}`);
      }
      return res.json();
    })
    .then(data => {
      console.log("Jobs fetched:", data);
      tableBody.innerHTML = "";
      
      if (!data || data.length === 0) {
        // Show empty state
        showEmptyState();
      } else {
        // Hide empty state and show jobs
        hideEmptyState();
        data.forEach(job => addJobToTable(job));
      }
    })
    .catch(err => {
      console.error("Error loading jobs:", err);
      // Show a user-friendly message
      tableBody.innerHTML = `<tr><td colspan='4' style='text-align: center; color: red;'>
        Failed to load jobs: ${err.message}<br>
        Please check if the backend is running on <a href='http://localhost:8080' target='_blank'>http://localhost:8080</a>
      </td></tr>`;
    });
}

// Add one job to the table
function addJobToTable(job) {
  const row = document.createElement('tr');
  // Add status styling based on status value
  const statusClass = getStatusClass(job.status);
  
  row.innerHTML = `
    <td><strong>${escapeHtml(job.jobTitle)}</strong></td>
    <td>${escapeHtml(job.company)}</td>
    <td><span class="status-badge ${statusClass}">${escapeHtml(job.status)}</span></td>
    <td><button class="action-btn" onclick="deleteJob(${job.id}, this)">Delete</button></td>
  `;
  tableBody.appendChild(row);
  
  hideEmptyState();
}

// Get status class for styling
function getStatusClass(status) {
  if (!status) return 'status-default';
  
  switch(status.toLowerCase()) {
    case 'applied':
      return 'status-applied';
    case 'interviewing':
      return 'status-interviewing';
    case 'offer':
      return 'status-offer';
    case 'rejected':
      return 'status-rejected';
    default:
      return 'status-default';
  }
}

// Delete a job
function deleteJob(id, btn) {
  if (!confirm("Are you sure you want to delete this job?")) {
    return;
  }
  
  // Disable button during deletion
  btn.disabled = true;
  btn.textContent = 'Deleting...';
  
  fetch(`${API_URL}/${id}`, {
    method: "DELETE"
  })
    .then(res => {
      console.log("Delete response status:", res.status);
      if (!res.ok) {
        throw new Error(`HTTP error! status: ${res.status}`);
      }
      console.log("Job deleted successfully");
      const row = btn.closest('tr');
      row.remove();
      
      // Check if table is empty now
      if (tableBody.children.length === 0) {
        showEmptyState();
      }
    })
    .catch(err => {
      console.error("Error deleting job:", err);
      alert(`Failed to delete job: ${err.message}`);
      // Re-enable button on error
      btn.disabled = false;
      btn.textContent = 'Delete';
    });
}

// Helper functions
function showEmptyState() {
  const emptyState = document.getElementById('empty-state');
  if (emptyState) {
    emptyState.style.display = 'block';
  }
}

function hideEmptyState() {
  const emptyState = document.getElementById('empty-state');
  if (emptyState) {
    emptyState.style.display = 'none';
  }
}

// Escape HTML to prevent XSS
function escapeHtml(text) {
  const div = document.createElement('div');
  div.textContent = text;
  return div.innerHTML;
}
document.addEventListener("DOMContentLoaded", () => {
  const checkboxes = document.querySelectorAll("input[type='checkbox'][data-task]");

  // Restore saved state
  checkboxes.forEach(cb => {
    const key = `checklist:${cb.dataset.task}`;
    const saved = localStorage.getItem(key);

    if (saved === "true") {
      cb.checked = true;
    }

    cb.addEventListener("change", () => {
      localStorage.setItem(key, cb.checked);
      updateAllProgress();
    });
  });

  updateAllProgress();
});

function updateAllProgress() {
  const progresses = document.querySelectorAll(".checklist-progress");

  progresses.forEach(progress => {

    const container = progress.parentElement;
    const containerCheckboxes = container.querySelectorAll("input[type='checkbox'][data-task]");
    const checked = container.querySelectorAll("input[type='checkbox'][data-task]:checked");

    progress.textContent = `${checked.length} / ${containerCheckboxes.length} tasks completed`;
  });
}

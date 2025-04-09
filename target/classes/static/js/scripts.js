/**
 * ChatGPT Logger - Client-seitiges JavaScript
 */

// Wenn das DOM vollständig geladen ist
document.addEventListener('DOMContentLoaded', function() {
    // Größe der Textfelder automatisch anpassen
    const textareas = document.querySelectorAll('textarea');
    textareas.forEach(textarea => {
        textarea.addEventListener('input', function() {
            this.style.height = 'auto';
            this.style.height = (this.scrollHeight) + 'px';
        });
    });

    // Bestätigungsdialoge für Lösch-Buttons
    const deleteForms = document.querySelectorAll('form[onsubmit*="confirm"]');
    deleteForms.forEach(form => {
        form.addEventListener('submit', function(event) {
            const message = this.getAttribute('onsubmit').match(/'([^']*)'/) || '';
            const confirmMsg = message[1] || 'Sind Sie sicher?';
            
            if (!window.confirm(confirmMsg)) {
                event.preventDefault();
            }
        });
    });

    // Tooltips initialisieren (falls vorhanden)
    if (typeof bootstrap !== 'undefined' && bootstrap.Tooltip) {
        const tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'));
        tooltipTriggerList.map(function(tooltipTriggerEl) {
            return new bootstrap.Tooltip(tooltipTriggerEl);
        });
    }

    // Focus auf erste Eingabefelder in Formularen
    const forms = document.querySelectorAll('form');
    forms.forEach(form => {
        const input = form.querySelector('input, textarea');
        if (input) {
            input.focus();
        }
    });
});
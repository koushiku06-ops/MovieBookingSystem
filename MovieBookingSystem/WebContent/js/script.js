// Handles interactive seat selection on seat_select.jsp
function initSeatSelection(pricePerRegular) {
    var selected = [];
    var seats = document.querySelectorAll('.seat:not(.BOOKED)');
    var totalEl = document.getElementById('totalAmount');
    var countEl = document.getElementById('seatCount');
    var hiddenInputsContainer = document.getElementById('hiddenSeatInputs');
    var multipliers = { REGULAR: 1, PREMIUM: 1.5, VIP: 2 };

    seats.forEach(function (seat) {
        seat.addEventListener('click', function () {
            var id = seat.getAttribute('data-id');
            var type = seat.getAttribute('data-type');

            if (selected.indexOf(id) === -1) {
                if (selected.length >= 10) {
                    alert('Maximum 10 seats can be booked at a time.');
                    return;
                }
                selected.push(id);
                seat.classList.add('selected');
            } else {
                selected.splice(selected.indexOf(id), 1);
                seat.classList.remove('selected');
            }
            updateSummary();
        });
    });

    function updateSummary() {
        var total = 0;
        selected.forEach(function (id) {
            var seatEl = document.querySelector('.seat[data-id="' + id + '"]');
            var type = seatEl.getAttribute('data-type');
            total += pricePerRegular * multipliers[type];
        });
        countEl.textContent = selected.length;
        totalEl.textContent = total.toFixed(2);

        hiddenInputsContainer.innerHTML = '';
        selected.forEach(function (id) {
            var input = document.createElement('input');
            input.type = 'hidden';
            input.name = 'seatIds';
            input.value = id;
            hiddenInputsContainer.appendChild(input);
        });
    }
}

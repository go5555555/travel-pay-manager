document.addEventListener('DOMContentLoaded', () => {
    const submitBtn = document.getElementById('splitAmountSubmit');
    const memberInputs = document.querySelectorAll('.member-amount');

    submitBtn.addEventListener('click', async () => {

        const data = {
            expenseId: document.getElementById('expenseId').value,
            creditorId:document.getElementById('creditorId').value,
            personalAmounts: Array.from(memberInputs).map(input => ({
                debtorId: input.dataset.userId,
                splitAmount: Number(input.value)
            }))
        };

        const response = await fetch('/settlement/register', {
            method: 'POST',
            headers: { 'Content-Type': 'application/json' },
            body: JSON.stringify(data)
        });

        if (response.ok) {
            alert('登録完了！');
        } else {
            alert('登録に失敗しました');
        }
    });
});
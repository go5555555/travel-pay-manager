document.getElementById('totalAmountSubmit').onclick = async() => {
    // 1. 画面の入力値からリクエストデータ（JSON）を組み立てる
    const requestData = {
        groupId: Number(document.getElementById('groupId').value),
        eventId: Number(document.getElementById('eventId').value),
        creditorId: Number(document.getElementById('creditorId').value),
        type: document.getElementById('type').value,
        totalAmount: document.getElementById('totalAmount').value
    };

    const response = await fetch('/expense/register', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(requestData)
    });

    if (response.ok) {
        const result = await response.json();
        alert('登録成功！');
        window.location.href = `/settlement/form/${result.expense.expenseId}`
            } else {
        const errorText = await response.text();
        alert('登録失敗：' + errorText);
    }
}
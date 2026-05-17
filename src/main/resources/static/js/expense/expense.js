document.getElementById('totalAmountSubmit').onclick = async() => {
    // 1. 画面の入力値からリクエストデータ（JSON）を組み立てる
    const requestData = {
        groupId: Number(document.getElementById('groupId').value),
        eventId: Number(document.getElementById('eventId').value),
        payUserId: Number(document.getElementById('payUserId').value),
        type: document.getElementById('type').value,
        totalAmount: document.getElementById('totalAmount').value
    };

    // 2. fetch で Java の API を叩く
    const response = await fetch('/expense/register', {
        method: 'POST',
        headers: {
            'Content-Type': 'application/json'
        },
        body: JSON.stringify(requestData)
    });

    // 3. 結果を受け取る
    if (response.ok) {
        const result = await response.json();
        alert('登録成功！');
        window.location.href = '/settlement/page'
    } else {
        const errorText = await response.text();
        alert('登録失敗：' + errorText);
    }
}
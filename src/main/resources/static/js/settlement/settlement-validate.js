document.addEventListener('DOMContentLoaded', () => {
    const memberInputs = document.querySelectorAll('.member-amount');
    const correctTotal = Number(document.getElementById('correctTotal').value);
    const submitBtn = document.getElementById('splitAmountSubmit');

    const msgArea = document.createElement('p');
    msgArea.style.fontWeight = 'bold';
    submitBtn.parentNode.insertBefore(msgArea, submitBtn);

    const validateSettlement = () => {
        let currentSum = 0;
        let hasDecimal = false;

        memberInputs.forEach(input => {
            const val = input.value;
            const numVal = Number(val);

            currentSum += numVal;

            if (val.includes('.') || !Number.isInteger(numVal)) {
                hasDecimal = true;
            }
        });

        const diff = correctTotal - currentSum;

        if (hasDecimal) {
            submitBtn.disabled = true;
            msgArea.innerText = "❌ 小数（端数）が含まれています。整数で入力してください。";
            msgArea.style.color = "orange";
        } else if (diff !== 0) {
            submitBtn.disabled = true;
            msgArea.innerText = `❌ 合計が一致しません（差額: ${diff}円）`;
            msgArea.style.color = "red";
        } else {
            submitBtn.disabled = false;
            msgArea.innerText = "✅ 合計金額が一致しました。登録可能です！";
            msgArea.style.color = "green";
        }
    };

    memberInputs.forEach(input => {
        input.addEventListener('blur', validateSettlement);
    });

    validateSettlement();
});
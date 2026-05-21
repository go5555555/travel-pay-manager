// 画面読み込み時に実行
window.onload = async () => {
    const dummyUserId = 1; // 一旦固定のユーザーID

    const response = await fetch('/group/all', {
        method: 'POST',
        headers: { 'Content-Type': 'application/json' },
        body: JSON.stringify({ userId: dummyUserId })
    });

    if (response.ok) {
        const groups = await response.json();
        console.log(groups);
        renderGroupList(groups);
    }
};

function renderGroupList(groups) {
                const listContainer = document.getElementById('groupList');
                listContainer.innerHTML = '';

                groups.forEach(group => {
                    const li = document.createElement('li');
                    li.textContent = group.group.groupName;

                    li.style.cursor = 'pointer';
                    li.style.color = 'blue';
                    li.style.textDecoration = 'underline';

                    li.onclick = () => {
                        const groupId = group.group.groupId;
                        window.location.href = `/event/page/${groupId}`;
                    };

                    listContainer.appendChild(li);
                });
            }
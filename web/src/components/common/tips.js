export default {
    pushMessage(message) {
        if (!message) return;
        
        const container = document.querySelector('#tips_Container');
        const originTop = 100;

        message.seq = 0;

        const length = container.childElementCount;
        if (length > 0) {
            message.seq = parseInt(container.children[length - 1].getAttribute('data-seq')) + 1;
            const height = container.children[length - 1].offsetHeight;
            container.style.top = `${parseInt(container.style.top) - height - 15}px`;
        }
        else {
            container.style.top = `${originTop}px`;
        }
        const span = document.createElement('span');
        const div = document.createElement('div');

        span.textContent = message.message;
        div.setAttribute('data-seq', message.seq);
        div.classList.add('tips_', message.type);

        setTimeout(() => {
            div.classList.add('hide');
            const latest = container.children[container.childElementCount - 1];
            const seq = parseInt(latest.getAttribute('data-seq'));

            if (seq !== message.seq) {
                const self = container.querySelector(`[data-seq="${message.seq}"]`);
                const timeoutID = parseInt(self.getAttribute('data-timeoutID'));
                clearTimeout(timeoutID);
            }
        }, 3000);

        const timeoutID = setTimeout(() => {
            const notHide = container.querySelectorAll('.tips_:not(.hide)');
            if (notHide.length === 0) {
                container.style.top = `${originTop}px`;
                container.innerHTML = '';
            }
        }, 5000);

        div.setAttribute('data-timeoutID', timeoutID);

        div.appendChild(span);
        container.appendChild(div);
    }
}
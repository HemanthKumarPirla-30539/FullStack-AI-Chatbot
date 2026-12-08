
const sendBtn = document.getElementById("send-btn");
const messageInput = document.getElementById("message");
const chatBox = document.getElementById("chat-box");

sendBtn.addEventListener("click", async function () {

    const message = messageInput.value.trim();

    if (message === "") return;

    const userMessage = document.createElement("p");
    userMessage.textContent = "You: " + message;
    chatBox.appendChild(userMessage);

    messageInput.value = "";

    try {
        const response = await fetch("http://localhost:8888/chat", {
            method: "POST",
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify({ message: message })
        });

        const data = await response.json();

        const botMessage = document.createElement("p");
        botMessage.textContent = "Gemini: " + data.response;
        chatBox.appendChild(botMessage);

    } catch (error) {
        const botMessage = document.createElement("p");
        botMessage.textContent = "Error connecting to backend.";
        chatBox.appendChild(botMessage);
        console.error(error);
    }
});

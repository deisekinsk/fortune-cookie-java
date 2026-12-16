const API_URL = "/api/sentences";

const sentenceElement = document.getElementById("sentence");
const nextButton = document.getElementById("next-button");
const searchButton = document.getElementById("search-button");
const idInput = document.getElementById("sentence-id");

async function getRandomSentence() {
    sentenceElement.textContent = "Buscando sua mensagem...";

    try {
        const response = await fetch(`${API_URL}/random`);

        if (!response.ok) {
            throw new Error("Não foi possível carregar a mensagem!");
        }

        const sentence = await response.json();
        sentenceElement.textContent = sentence.text;

    } catch (error) {
        console.error(error);
        sentenceElement.textContent = "Não foi possível carregar sua mensagem. Tente novamente.";
    }
}

async function getSentenceById() {
    const id = idInput.value;

    if (!id || id < 1) {
        sentenceElement.textContent = "Por favor, digite um número de ID válido.";
        return;
    }

    sentenceElement.textContent = `Buscando mensagem #${id}...`;

    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (response.status === 404) {
            sentenceElement.textContent = `Nenhuma mensagem encontrada com o ID ${id}.`;
            return;
        }

        if (!response.ok) {
            throw new Error("Erro ao buscar mensagem por ID.");
        }

        const sentence = await response.json();
        sentenceElement.textContent = sentence.text;

    } catch (error) {
        console.error(error);
        sentenceElement.textContent = "Não foi possível carregar sua mensagem. Tente novamente.";
    }
}

// Carrega a primeira mensagem ao abrir a página
getRandomSentence();

// Eventos dos botões
nextButton.addEventListener("click", getRandomSentence);
searchButton.addEventListener("click", getSentenceById);

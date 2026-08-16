const botao =  document.getElementById("btn-mensagem");
const textoSaida = document.getElementById("saida");

botao.addEventListener("click", function() {
    axios.get("/api/mensagem").then(function(response) {
        textoSaida.textContent = response.data.texto;
        console.log(response);
    });
});

var lista = document.getElementById("lista-alunos");

axios.get("/api/alunos").then(function(response){
    const alunos = response.data;
    lista.innerHtml = "";

    for(var i = 0; i < alunos.length; i++) {
        const aluno = alunos[i];
        const li = document.createElement("li");
        li.textContent = aluno.nome + " - " + aluno.turma;
        lista.appendChild(li);
    }
});
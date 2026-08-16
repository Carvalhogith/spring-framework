const lista = document.getElementById("lista-produtos")
axios.get("/api/produtos").then(function(response) {
    if (response.status == 200) {
        const produtos = response.data;

        lista.innerHTML = "";

        for(var i = 0; i < produtos.length; i++) {
            const produto = produtos[i];
            const li =  document.createElement("li");

            li.textContent = produto.nome + " - R$" + produto.preco + " - em estoque " + produto.estoque;
            lista.appendChild(li)
        }
    } else {
        const li = document.createElement("li");
        li.textContent = "Ocorreu um erro."
        lista.appendChild(li);
    }
})
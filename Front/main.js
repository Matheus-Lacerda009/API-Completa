document.getElementById("formPost").addEventListener("submit", async (event) => {
    event.preventDefault();
    try{
        const obj = {"nome" : document.getElementById("nomePost").value};
        const resposta = await fetch("http://localhost:8081/tabela", {
            method : "POST",
            headers : {"Content-Type" : "application/json"},
            body : JSON.stringify(obj)
        });
        const retorno = await resposta.json();
    } catch (error) {
        console.log(error);
    }
});


document.getElementById("getTodos").addEventListener("click", async (event) => {
    event.preventDefault();
    const resultado = document.getElementById("resultadoBusca");
    try{
        const resposta = await fetch("http://localhost:8081/tabela", {
            method : "GET"
        });
        const retorno = await resposta.json();
        let res = "";
        for(let i = 0; i < retorno.length; i++){
            res += `<p>> Id: ${retorno[i].id} | Nome: ${retorno[i].nome}<p><br>`;
        }
        resultado.innerHTML = res;
    } catch (error) {
        console.log(error);
    }
});

document.getElementById("formGetId").addEventListener("submit", async (event) => {
    event.preventDefault();
    const resultado = document.getElementById("resultadoBusca");
    try{
    const id = document.getElementById("idGet").value;
        const resposta = await fetch(`http://localhost:8081/tabela/${id}`, {
            method : "GET"
        });
        const retorno = await resposta.json();
        resultado.innerHTML = `<p>> Id: ${retorno.id} | Nome: ${retorno.nome}<p><br>`;
    } catch (error) {
        console.log(error);
    }
});

document.getElementById("formPut").addEventListener("submit", async (event) => {
    event.preventDefault();
    try{
    const obj = {
        "id" : document.getElementById("idPut").value,
        "nome" : document.getElementById("nomePut").value
            };
        const resposta = await fetch(`http://localhost:8081/tabela`, {
            method : "PUT",
            headers : {"Content-Type" : "application/json"},
            body : JSON.stringify(obj)
        });
        const retorno = await resposta.json();
    } catch (error) {
        console.log(error);
    }
});

document.getElementById("formDelete").addEventListener("submit", async (event) => {
    event.preventDefault();
    try{
        const id = document.getElementById("idDelete").value;
        const resposta = await fetch(`http://localhost:8081/tabela/${id}`, {
            method : "DELETE"
        });
    } catch (error) {
        console.log(error);
    }
});
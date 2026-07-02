open class Produto(
    val nome: String,
    private var preco: Double,
    val quantidadeEstoque: Int,
){

    fun getpreco():Double {
return preco
    }

    fun aplicarDesconto(percentual: Double){
        if (percentual < 0 || percentual > 100) {
            println("Percentual inválido")
            return
        }

        val desconto = preco * percentual / 100

        preco = preco - desconto
}
}

fun main() {

    fun main() {

        val leite = ProdutoPerecivel(
            "Leite",
            5.50,
            10,
            "2026/06/20"
        )

        val queijo = ProdutoPerecivel(
            "Queijo",
            20.0,
            5,
            "2026/12/01"
        )

        println(leite.estaVencido("2026/07/01"))
        println(queijo.estaVencido("2026/07/01"))
    }

    val produto1 = Produto(nome = "Arroz", 8.50, 100)
    val produto2 = Produto(nome = "Feijão", 7.00, 200)
    val produto3 = Produto(nome = "Macarrão", 4.50, 200)

    produto1.aplicarDesconto(10.0)

    println(produto1.getpreco())


    println("Produto: ${produto1.nome} | Preço R$ ${"%.2f".format(produto1.getpreco())} | quantidadeEstoque: ${produto1.quantidadeEstoque}")
    println("Produto: ${produto2.nome} | Preço R$ ${"%.2f".format(produto2.getpreco())} | quantidadeEstoque: ${produto2.quantidadeEstoque}")
    println("Produto: ${produto3.nome} | Preço R$ ${"%.2f".format(produto3.getpreco())} | quantidadeEstoque: ${produto3.quantidadeEstoque}")
}



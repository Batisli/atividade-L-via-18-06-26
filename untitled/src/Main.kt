class Produto(
    val nome: String,
    val preco: Double,
    val quantidadeEstoque: Int,
)

fun main() {
    val produto1 = Produto(nome = "Arroz", 8.50, 100)
    val produto2 = Produto(nome = "Feijão", 7.00, 200)
    val produto3 = Produto(nome = "Macarrão", 4.50, 200)

    println("Produto: ${produto1.nome} | Preço R$ ${"%.2f".format(produto1.preco)} | quantidadeEstoque: ${produto1.quantidadeEstoque}")
    println("Produto: ${produto2.nome} | Preço R$ ${"%.2f".format(produto2.preco)} | quantidadeEstoque: ${produto2.quantidadeEstoque}")
    println("Produto: ${produto3.nome} | Preço R$ ${"%.2f".format(produto3.preco)} | quantidadeEstoque: ${produto3.quantidadeEstoque}")
}



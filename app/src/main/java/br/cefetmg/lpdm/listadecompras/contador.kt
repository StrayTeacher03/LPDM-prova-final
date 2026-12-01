package br.cefetmg.lpdm.listadecompras

/**
 * Devolve o texto exibido acima da lista, conforme a quantidade de itens.
 * Fica fora de qualquer composable, é pública e usa `when` como expressão.
 */
fun mensagemDoContador(quantidade: Int): String = when (quantidade) {
    0 -> "Sua lista está vazia"
    1 -> "1 item na lista"
    else -> "$quantidade itens na lista"
}

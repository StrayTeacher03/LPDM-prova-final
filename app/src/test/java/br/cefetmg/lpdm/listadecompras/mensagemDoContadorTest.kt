package br.cefetmg.lpdm.listadecompras

import org.junit.Assert.assertEquals
import org.junit.Test

class MensagemDoContadorTest {

    @Test
    fun ListaVazia() {
        assertEquals("Sua lista está vazia", mensagemDoContador(0))
    }

    @Test
    fun UmItem() {
        assertEquals("1 item na lista", mensagemDoContador(1))
    }

    @Test
    fun TresItens() {
        assertEquals("3 itens na lista", mensagemDoContador(3))
    }
}

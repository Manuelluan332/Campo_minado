package Brcod3;

import modelo.Campo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class testTest {
private Campo campo;
 @BeforeEach

 void IniciarTest(){
     campo = new Campo(3,3);
 }
    @Test
    void TestaVizinhosDistanciaEsquerda(){
        Campo vizinho = new Campo(3,2);
        boolean resultado = campo.adicionaVizinho(vizinho);
        assertTrue(resultado);
    }  @Test
    void TestaVizinhosDistanciaDireita(){
        Campo vizinho = new Campo(3,4);
        boolean resultado = campo.adicionaVizinho(vizinho);
        assertTrue(resultado);

    }
    @Test
    void TestaVizinhosDistanciaEmbaixo(){
        Campo vizinho = new Campo(4,3);
        boolean resultado = campo.adicionaVizinho(vizinho);
        assertTrue(resultado);
    }
    @Test
    void TestaVizinhosDistancia2(){
        Campo vizinho = new Campo(2,2);
        boolean resultado = campo.adicionaVizinho(vizinho);
        assertTrue(resultado);
    }
    @Test
    void testeNaoVizinho(){
        Campo vizinho = new Campo(1,1);
        boolean resultado = campo.adicionaVizinho(vizinho);
        assertFalse(resultado);
    }
    @Test
    void testeValorPadraoAtributoMarca(){
        assertFalse(campo.isMarcado());
    }
    @Test
    void testeAlternaMarcacao(){
     campo.altenarMarcacao();
        assertTrue(campo.isMarcado());

    }
    @Test
    void testeAlternaMarcacaoDuasVezes(){
     campo.altenarMarcacao();
     campo.altenarMarcacao();
        assertFalse(campo.isMarcado());

    }
}
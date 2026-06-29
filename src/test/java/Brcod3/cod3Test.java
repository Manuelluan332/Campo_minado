package Brcod3;

import excecao.ExplosaoException;
import modelo.Campo;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class cod3Test {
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
    void testeAlternaMarcacaoDuasVezesChamada(){
     campo.altenarMarcacao();
     campo.altenarMarcacao();
        assertFalse(campo.isMarcado());

    }
    @Test
    void abrirCampoNaominadoMarcacao(){
        assertTrue(campo.abrir());

    } @Test
    void testeAbirCampoNaoMarcado(){
     campo.altenarMarcacao();
        assertFalse(campo.abrir());

    }
    @Test
    void testeAbirMinadoMarcado(){
     campo.altenarMarcacao();
     campo.minar();
        assertFalse(campo.abrir());

    } @Test
    void testeAbirMinadoNaoMarcado(){
    campo.minar();
     assertThrows(ExplosaoException.class, ()->{
        campo.abrir();
     });
    }

    @Test
    void testeComVizinhos1(){
     Campo campo11 = new Campo(1,1);
     Campo campo22 = new Campo(2,2);
     campo22.adicionaVizinho(campo11);

     campo.adicionaVizinho(campo22);
     campo.abrir();

        assertTrue(campo22.isAberto() && campo11.isAberto());
    }

    @Test
    void testeComVizinhos2(){
     Campo campo11 = new Campo(1,1);
     Campo campo12 = new Campo(1,1);
     campo12.minar();

     Campo campo22 = new Campo(2,2);
     campo22.adicionaVizinho(campo11);
     campo22.adicionaVizinho(campo12);

     campo.adicionaVizinho(campo22);
     campo.abrir();
        assertTrue(campo22.isAberto() && campo11.isFechado());
    }
}
package interfaces;

import entidades.Compromisso;
import java.util.List;

/**
 *
 * @author gabriel_piske
 */
public interface ICRUDCompromisso {
    Compromisso inserir(Compromisso comp);
    Compromisso alterar(Compromisso comp);
    void deletar(int id);
    Compromisso consultar(int id);
    List<Compromisso> consultar();
}

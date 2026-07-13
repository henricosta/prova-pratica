package com.pedrohenrique.funcionarios.service;

import com.pedrohenrique.funcionarios.db.Database;
import com.pedrohenrique.funcionarios.model.Dependente;
import com.pedrohenrique.funcionarios.model.Funcionario;
import com.pedrohenrique.funcionarios.model.Setor;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.*;

class FuncionarioServiceTest {

    private Database db;
    private FuncionarioService service;
    private Setor setorTI;
    private Setor setorRH;

    @BeforeEach
    void setUp() {
        db = Database.getInstance();
        db.getFuncionarios().clear();
        db.getSetores().clear();

        setorTI = new Setor("TI-001", "TI");
        setorRH = new Setor("RH-001", "RH");
        db.insertSetor(setorTI);
        db.insertSetor(setorRH);

        service = new FuncionarioService();
    }

    // --- inserir ---

    @Test
    void inserirDeveLancarExcecaoQuandoNomeNulo() {
        Funcionario f = new Funcionario(null, null, "MAT-001", setorTI);
        assertThrows(IllegalArgumentException.class, () -> service.inserir(f));
    }

    @Test
    void inserirDeveLancarExcecaoQuandoNomeVazio() {
        Funcionario f = new Funcionario("  ", null, "MAT-001", setorTI);
        assertThrows(IllegalArgumentException.class, () -> service.inserir(f));
    }

    @Test
    void inserirDeveLancarExcecaoQuandoMatriculaNula() {
        Funcionario f = new Funcionario("Ana", null, null, setorTI);
        assertThrows(IllegalArgumentException.class, () -> service.inserir(f));
    }

    @Test
    void inserirDeveLancarExcecaoQuandoSetorNulo() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", null);
        assertThrows(IllegalArgumentException.class, () -> service.inserir(f));
    }

    @Test
    void inserirDeveLancarExcecaoQuandoSetorNaoExiste() {
        Setor inexistente = new Setor();
        inexistente.setCodigo("XPTO");
        Funcionario f = new Funcionario("Ana", null, "MAT-001", inexistente);
        assertThrows(IllegalArgumentException.class, () -> service.inserir(f));
    }

    @Test
    void inserirDeveFuncionarComDadosValidos() {
        Funcionario f = new Funcionario("Ana Silva", null, "MAT-001", setorTI);
        service.inserir(f);
        assertNotNull(f.getId());
        assertEquals(1, db.getFuncionarios().size());
        assertEquals("TI-001", f.getSetor().getCodigo());
    }

    // --- atualizar ---

    @Test
    void atualizarDeveLancarExcecaoQuandoIdNulo() {
        Funcionario f = new Funcionario();
        assertThrows(IllegalArgumentException.class, () -> service.atualizar(f));
    }

    @Test
    void atualizarDeveLancarExcecaoQuandoFuncionarioNaoExiste() {
        Funcionario f = new Funcionario();
        f.setId(999L);
        assertThrows(IllegalArgumentException.class, () -> service.atualizar(f));
    }

    @Test
    void atualizarDeveAlterarNome() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", setorTI);
        service.inserir(f);

        Funcionario dados = new Funcionario();
        dados.setId(f.getId());
        dados.setNome("Ana Souza");
        service.atualizar(dados);

        assertEquals("Ana Souza", db.getFuncionarios().get(0).getNome());
    }

    // --- deletar ---

    @Test
    void deletarDeveLancarExcecaoQuandoIdNulo() {
        assertThrows(IllegalArgumentException.class, () -> service.deletar(null));
    }

    @Test
    void deletarDeveRemoverFuncionario() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", setorTI);
        service.inserir(f);
        assertEquals(1, db.getFuncionarios().size());

        service.deletar(f.getId());
        assertEquals(0, db.getFuncionarios().size());
    }

    // --- adicionarDependente ---

    @Test
    void adicionarDependenteDeveLancarExcecaoQuandoNomeNulo() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", setorTI);
        service.inserir(f);

        Dependente d = new Dependente(null, null);
        assertThrows(IllegalArgumentException.class, () -> service.adicionarDependente(f.getId(), d));
    }

    @Test
    void adicionarDependenteDeveLancarExcecaoQuandoFuncionarioNaoExiste() {
        Dependente d = new Dependente("João", null);
        assertThrows(IllegalArgumentException.class, () -> service.adicionarDependente(999L, d));
    }

    @Test
    void adicionarDependenteDeveFuncionarCorretamente() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", setorTI);
        service.inserir(f);

        Dependente d = new Dependente("João", null);
        service.adicionarDependente(f.getId(), d);

        assertEquals(1, f.getDependentes().size());
        assertNotNull(d.getId());
        assertEquals("João", f.getDependentes().get(0).getNome());
    }

    // --- removerDependente ---

    @Test
    void removerDependenteDeveFuncionarCorretamente() {
        Funcionario f = new Funcionario("Ana", null, "MAT-001", setorTI);
        service.inserir(f);

        Dependente d = new Dependente("João", null);
        service.adicionarDependente(f.getId(), d);
        assertEquals(1, f.getDependentes().size());

        service.removerDependente(f.getId(), d.getId());
        assertEquals(0, f.getDependentes().size());
    }

    // --- listarFuncionariosPorSetor ---

    @Test
    void listarFuncionariosPorSetorDeveAgruparCorretamente() {
        Funcionario f1 = new Funcionario("Carlos", null, "MAT-001", setorTI);
        Funcionario f2 = new Funcionario("Ana", null, "MAT-002", setorTI);
        Funcionario f3 = new Funcionario("Bruno", null, "MAT-003", setorRH);
        service.inserir(f1);
        service.inserir(f2);
        service.inserir(f3);

        Map<Setor, List<Funcionario>> agrupado = service.listarFuncionariosPorSetor();

        assertEquals(2, agrupado.size());
        assertEquals(2, agrupado.get(setorTI).size());
        assertEquals(1, agrupado.get(setorRH).size());
    }

    @Test
    void listarFuncionariosPorSetorDeveOrdenarPorNome() {
        Funcionario f1 = new Funcionario("Carlos", null, "MAT-001", setorTI);
        Funcionario f2 = new Funcionario("Ana", null, "MAT-002", setorTI);
        service.inserir(f1);
        service.inserir(f2);

        Map<Setor, List<Funcionario>> agrupado = service.listarFuncionariosPorSetor();

        List<Funcionario> ti = agrupado.get(setorTI);
        assertEquals("Ana", ti.get(0).getNome());
        assertEquals("Carlos", ti.get(1).getNome());
    }

}

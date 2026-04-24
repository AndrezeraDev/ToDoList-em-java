public class Todo {
    private String descricao;
    private boolean concluida;

    public Todo(String descricao){
        this.descricao = descricao;
        this.concluida = false;
    }

    public String getDescricao(){
        return descricao;
    }

    public boolean isConcluida(){
        return concluida;
    }

    public void concluir(){
        this.concluida = true;
    }

    public void exibir(){
        String status = concluida ? "[✓]" : "[ ]";
        System.out.println(status + " " + descricao);
    }


}

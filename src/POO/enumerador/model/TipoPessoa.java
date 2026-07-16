package POO.enumerador.model;

public enum TipoPessoa {
    PESSOA_FISICA(1, "pessoa física"){
        @Override
        public double desconto() {
            return 0.2;
        }
    },
    PESSOA_JURIDICA(2, "pessoa jurídica"){
        @Override
        public double desconto() {
            return 0.3;
        }
    };

    private int id;
    private String nome;

    public int getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    TipoPessoa(int id, String nome) {
        this.id = id;
        this.nome = nome;
    }

    public static TipoPessoa valueOf(Integer id){
        if (id == null) return null;

        for (TipoPessoa tipoPessoa : TipoPessoa.values()){
            if (tipoPessoa.id == id){
                return tipoPessoa;
            }
        }
        return null;
    }

    public abstract double desconto();
}

CREATE TABLE tb_products() {
    id SERIAL PRIMARY KEY,
    nome VARCHAR(25) NOT NULL,
    codigoBarras VARCHAR(12) NOT NULL,
    quantidadeMinima INT NO NULL,
    saldoInicial INT,
    dataCriacao TIMESTAMP NOT NULL DEFAULT NOW();
}
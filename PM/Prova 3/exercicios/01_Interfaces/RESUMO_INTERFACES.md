# Resumo — Bloco 1: Interfaces e Habilidades

## 1. Conceitos-Chave
- **Interface** define um contrato (o que a classe *sabe fazer*), sem atributos de instância e sem construtor.
- Métodos na interface são `public` por padrão (não precisa escrever `public`).
- Uma classe pode implementar **várias** interfaces: `class Drone implements IRecarregavel, IVoador`.
- Sempre use `@Override` ao implementar métodos da interface.
- **No papel (prova):** cada classe/interface representa um arquivo, então pode usar `public`. Em arquivo único no VS Code, só a classe do arquivo é `public`.

## 2. Robustez (Exceções)
- **Parâmetro inválido** (nulo, vazio, fora da faixa) no construtor ou método → `IllegalArgumentException`.
- **Estado atual não permite a operação** (desligado, sem bateria, já voando) → `IllegalStateException`.
- Sempre valide `s == null || s.isBlank()` nessa ordem para evitar `NullPointerException`.

## 3. UML com Interfaces
- Estereótipo `«interface»` acima do nome.
- Seta tracejada com ponta vazada (`..|>`) da classe para a interface.
- `-` privado, `+` público.

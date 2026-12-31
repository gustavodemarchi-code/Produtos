## Proposta 

- utilizar banco de dados virtual H2
- a troca de dados será via JSON
- as informações contidas nesse JSON são: codigo, nome, preco, marca
- utilizar Eclipse como editor
- para tester pode ser utilizado o sistema Postman
- conter os as seguintes url:

/produtos - metodo POST: onde acontece o "cadastro" do produto. Se a operação for sucesso retornar http 201, se der erro retornar status http 400

/produtos - método GET: lista com todos os produtos cadastrados

/produtos/{codigo} - método GET: no lugar da chave {codigo} será passado o codigo do produto e deverá buscar e retornar as informações do produto selecionado. Ao achar o produto deverá retornar status http 200, se não encontrar retornar status http 404

/produtos/{codigo} - método PUT: onde alterará os dados do produto. Se a operação for sucesso retornar http 200, se der erro retornar status http 400

/produto/{codigo} - método DELETE: onde excluirá o produto. Se a operação for sucesso retornar http 200, se der erro retornar status http 400

## Endpoints

| Método | URL | O que faz | Sucesso | Erro |
|---|---|-----|---|---|
| POST | /produtos | Cadastra um novo produto | 201 | 400 |
| GET | /produtos | Lista todos os produtos | 200 | |
| GET | /produtos/{codigo} | Busca um produto especifico | 200 | 404 |
| PUT | /produtos/{codigo} | Altera um produto  | 200 | 400 |
| DELETE | /produtos/{codigo} | Exclui um produto  | 200 | 400 |

## Exemplo de Json para requisição

```json
{
  "codigo": 10,
  "nome": "Mouse",
  "preco": 89.90,
  "marca": "Logitech"
}
```
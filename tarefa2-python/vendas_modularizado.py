

def ler_produto():
  
    print("\n--- Novo Produto ---")
    nome = input("Nome do produto (ou 'fim' para encerrar): ")
    
    if nome.lower() == 'fim':
        return None
    
    quantidade = int(input("Quantidade: "))
    preco = float(input("Preço unitário: R$ "))
    
    return (nome, quantidade, preco)


def ler_produtos():
  
    produtos = []
    
    while True:
        produto = ler_produto()
        if produto is None:
            break
        produtos.append(produto)
    
    return produtos


def calcular_subtotal(quantidade, preco_unitario):
    
    return quantidade * preco_unitario


def calcular_subtotal_geral(produtos):
   
    total = 0
    for nome, quantidade, preco in produtos:
        total += calcular_subtotal(quantidade, preco)
    return total


def calcular_desconto(subtotal):
  
    if subtotal > 500:
        percentual = 10
    elif subtotal > 200:
        percentual = 5
    else:
        percentual = 0
    
    valor_desconto = subtotal * (percentual / 100)
    return (percentual, valor_desconto)


def calcular_total(subtotal, valor_desconto):
   
    return subtotal - valor_desconto


def imprimir_cabecalho():
    print("\n" + "=" * 50)
    print("                  CUPOM FISCAL")
    print("=" * 50)


def imprimir_item(nome, quantidade, preco, subtotal):
  
    print(f"\n{nome}")
    print(f"  Qtd: {quantidade} x R$ {preco:.2f} = R$ {subtotal:.2f}")


def imprimir_totais(subtotal, percentual_desconto, valor_desconto, total):
   
    print("-" * 50)
    print(f"Subtotal: R$ {subtotal:.2f}")
    
    if percentual_desconto > 0:
        print(f"Desconto ({percentual_desconto}%): -R$ {valor_desconto:.2f}")
    
    print("=" * 50)
    print(f"TOTAL: R$ {total:.2f}")
    print("=" * 50)


def imprimir_rodape():
    print("\nObrigado pela preferência!")


def imprimir_cupom(produtos, subtotal_geral, percentual_desconto, 
                   valor_desconto, total_final):
    
    imprimir_cabecalho()
    
    for nome, quantidade, preco in produtos:
        subtotal_item = calcular_subtotal(quantidade, preco)
        imprimir_item(nome, quantidade, preco, subtotal_item)
    
    imprimir_totais(subtotal_geral, percentual_desconto, 
                   valor_desconto, total_final)
    
    imprimir_rodape()


def main():
    print("=== SISTEMA DE VENDAS ===\n")
    
    produtos = ler_produtos()
    
    subtotal_geral = calcular_subtotal_geral(produtos)
    percentual_desconto, valor_desconto = calcular_desconto(subtotal_geral)
    total_final = calcular_total(subtotal_geral, valor_desconto)
    
    imprimir_cupom(produtos, subtotal_geral, percentual_desconto, 
                  valor_desconto, total_final)

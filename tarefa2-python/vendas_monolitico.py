
def main():
    produtos = []
    quantidades = []
    precos = []
    
    print("=== SISTEMA DE VENDAS ===\n")
    
    while True:
        print("\n--- Novo Produto ---")
        nome = input("Nome do produto (ou 'fim' para encerrar): ")
        
        if nome.lower() == 'fim':
            break
            
        qtd = int(input("Quantidade: "))
        preco = float(input("Preço unitário: R$ "))
        
        produtos.append(nome)
        quantidades.append(qtd)
        precos.append(preco)
    
    subtotais = []
    subtotal_geral = 0
    
    for i in range(len(produtos)):
        subtotal_item = quantidades[i] * precos[i]
        subtotais.append(subtotal_item)
        subtotal_geral += subtotal_item
    
    percentual_desconto = 0
    if subtotal_geral > 500:
        percentual_desconto = 10
    elif subtotal_geral > 200:
        percentual_desconto = 5
    
    valor_desconto = subtotal_geral * (percentual_desconto / 100)
    total_final = subtotal_geral - valor_desconto
    
    print("\n" + "=" * 50)
    print("                  CUPOM FISCAL")
    print("=" * 50)
    
    for i in range(len(produtos)):
        print(f"\n{produtos[i]}")
        print(f"  Qtd: {quantidades[i]} x R$ {precos[i]:.2f} = R$ {subtotais[i]:.2f}")
    
    print("-" * 50)
    print(f"Subtotal: R$ {subtotal_geral:.2f}")
    
    if percentual_desconto > 0:
        print(f"Desconto ({percentual_desconto}%): -R$ {valor_desconto:.2f}")
    
    print("=" * 50)
    print(f"TOTAL: R$ {total_final:.2f} voce teve um desconto de R${valor_desconto}")
    print("=" * 50)
    print("\nObrigado pela preferência!")


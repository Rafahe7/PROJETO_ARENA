# PROJETO_ARENA
Trabalho/Projeto Final

Sistema:
Jogo de batalha em console feito em Java usando Programação Orientada a Objetos (herança, polimorfismo e encapsulamento), onde dá para cadastrar, listar, buscar, atacar e ver o relatório da arena.

Opção Escolhida: Opção B - Arena RPG

Nome do grupo: Ti-gres

Integrantes e o que cada um fez:

- Rafael de Oliveira: Divisão das tarefas da equipe e Menu principal (SistemaRPG) com validação.

- Otávio Novais: Estrutura da Arena de batalha (Arena), gerenciamento dos combates, controle de derrotados e relatório final.

- Luiz Gustavo de Almeida: Criação da Superclasse (Personagem) e ficou responsável por supervisionar os outros colegas em suas respectivas tarefas.

- Renato Hammes: Criação das subclasses (Guerreiro), (Arqueiro) e foi um Betatester apontando possíveis erros.

- Maria Eduarda Bull: Criação da subclasse (Mago) e foi uma Betatester.

## Subclasses Implementadas:

- Guerreiro: vida inicial 60+nível*10, defesa 8, atributo força e dano nível*2+força*3.
- Arqueiro: vida inicial 50+nível*10, defesa 5, atributo precisao e dano nível*3+precisao*3.
- Mago: vida inicial 40+nível*10, defesa 3, atributo poderMagico e dano nível*2+poderMagico*4.

## Extras:

- Não deixa cadastrar nome vazio ou só com espaços.
- Bloqueia cadastro de personagens com nome repetido.
- Só aceita as classes Guerreiro, Arqueiro ou Mago. (e se digitadas corretamente)
- Limita o nível entre 1 e 10.
- Limita o atributo principal entre 1 e 10.
- Impede que um personagem ataque a si mesmo e garante que a vida não fique negativa.


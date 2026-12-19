CQRS - Comand Query Responsability Segregation

<img width="551" height="351" alt="cqrs" src="https://github.com/user-attachments/assets/aaa43521-95dc-4b52-b5eb-7d808ec777ca" />

## PostgreSQL local

Na raiz, execute `docker compose -f infrastructure/docker-compose.yml up -d postgres-beautique`.
Confira o estado com `docker compose -f infrastructure/docker-compose.yml ps`.
O PostgreSQL usa a porta 3334 do host e guarda os dados no volume nomeado `beautique-data`.
O script de inicialização roda na primeira criação do banco.

Se você usava um diretório de dados anterior, faça backup antes de trocar de versão.
O novo volume começa vazio e não importa automaticamente o conteúdo da pasta antiga.

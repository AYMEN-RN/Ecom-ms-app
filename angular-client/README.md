# Client Angular — Ecom-ms-app

Interface web Angular pour consulter les clients, les produits et les factures exposés par les micro-services via la gateway Spring Cloud (`http://localhost:8888`).

## Prérequis

- Node.js 22+ et npm 10+

## Commandes

```bash
npm install        # Installation des dépendances
npm start          # Serveur de développement sur http://localhost:4200
npm run build      # Build de production dans dist/
```

Le proxy de développement (`proxy.conf.json`) redirige `/customer-service`, `/inventory-service` et `/billing-service` vers la gateway sur le port `8888`.

## Auteur

**Riani Aymen — GLSID** (`AYMEN-RN - GLSID`)

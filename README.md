### 🌱 Gestión Inteligente de Inversiones
Este sistema es una API REST desarrollada con Spring Boot para gestionar usuarios, fondos de inversión e inversiones en el contexto de una fintech orientada a fondos verdes (energías renovables, bonos de carbono, startups sostenibles).

# 🚀 Funcionalidades principales
El sistema permite que un usuario:

1. Registrar un usuario y registrar un fondo de inversión.
2. Crear una inversión de un usuario en un fondo.
3. Calcular y consultar la rentabilidad proyectada de esa inversión.

# 🏗️ Entities
👤 User
- userId (UUID)
- fullName (String)
- riskProfile (enum: CONSERVATIVE, MODERATE, AGGRESSIVE)
- availableAmount (decimal > 0)

💹 Fund
- fundId (UUID)
- fundName (String)
- risk (enum: LOW, HALF, HIGH)
- estimatedAnnualProfitability (decimal % > 0)

📈 Investment
- investmentId (UUID)
- user (UUID - reference User)
- fund (UUID - reference Fund)
- amountInvested (decimal > 0)
- investmentDate (date)
- projectedProfitability (decimal, calculada)

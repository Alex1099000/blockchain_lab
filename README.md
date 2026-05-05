# Результаты

## Задание 1. Подготовка окружения

Сделал, вроде все работает.

## Задание 2. Верификация и планировка большинства

Файл спецификации:

- deliverables/task2-majority.yaml

Политика была изменена на правило большинства из трех организаций:

- (Org1 & Org2) | (Org1 & Org3) | (Org2 & Org3)

Без обратных переходов:
- probability = 0.9997265
- expectedMessages = 3.0
- файл: prog-autom-consensus-analyzer/results/task2-majority/results.json


С обратными переходами была выбрана модель:
- model id = -1283529676
- probability = 1.0
- expectedMessages = 3.00082072441797
- backwardTransitions = [[0,1,-1],[0,-1,-1],[1,0,-1]]


## Задание 3. Политика для 4 организаций и симуляция

Файл спецификации:
- deliverables/task3-four-org-consensus.yaml

Использованные вероятности:
- Org1 = 0.92
- Org2 = 0.90
- Org3 = 0.89
- Org4 = 0.87

Политика подтверждения:
- (Org1 & Org3) | (Org1 & Org2) | Org4

Без обратных переходов:
- probability = 0.9882844
- expectedMessages = 4.0
- файл: prog-autom-consensus-analyzer/results/task3-four-org/results.json

С обратными переходами выбрал модель:
- model id = 863288480
- probability = 1.0
- expectedMessages = 4.047417853245431
- backwardTransitions = [[0,0,0,-1],[0,1,0,-1],[0,0,1,-1],[0,1,1,-1],[1,0,0,-1]]


### График

Путь к графику:

- prog-autom-consensus-analyzer/results/task3-four-org-backwards/graph.png

Комментарий:

Почти все модели дают вероятность около 1.0, потому что вероятности подтверждения организаций высокие, а правило консенсуса достаточно мягкое: достаточно Org4 или пары с Org1. Поэтому при добавлении обратных переходов вероятность сразу достигает 1.0, а дальше модели в основном отличаются средним числом сообщений: чем больше повторных отправок разрешено, тем выше стоимость.

### Запуск модуля планировщика

Лог:
- deliverables/task3-scheduler.log

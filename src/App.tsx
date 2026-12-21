import { useState } from 'react'

function App() {
  const [activeTab, setActiveTab] = useState('overview')
  const [expandedRecipe, setExpandedRecipe] = useState<string | null>(null)

  const vehicles = [
    {
      name: '🏎️ Спорткар',
      speed: 'Высокая',
      fuel: '80',
      health: '30',
      consumption: 'Средний',
      color: 'from-red-500 to-red-700',
      description: 'Быстрый и манёвренный. Идеален для гонок по бездорожью!'
    },
    {
      name: '🚛 Грузовик',
      speed: 'Низкая',
      fuel: '150',
      health: '80',
      consumption: 'Высокий',
      color: 'from-blue-500 to-blue-700',
      description: 'Медленный, но прочный. Большой бак и крепкий кузов!'
    }
  ]

  const recipes = [
    {
      name: 'Стальная пластина',
      icon: '⬜',
      result: 'x4',
      pattern: [
        ['I', 'I', 'I'],
        ['I', 'L', 'I'],
        ['I', 'I', 'I']
      ],
      key: { I: 'Железный слиток', L: 'Ведро лавы' }
    },
    {
      name: 'Двигатель',
      icon: '⚙️',
      result: 'x1',
      pattern: [
        ['I', 'I', 'I'],
        ['I', 'R', 'I'],
        ['I', 'I', 'I']
      ],
      key: { I: 'Железный слиток', R: 'Редстоун' }
    },
    {
      name: 'Колесо',
      icon: '⚫',
      result: 'x4',
      pattern: [
        [' ', 'I', ' '],
        ['I', 'L', 'I'],
        [' ', 'I', ' ']
      ],
      key: { I: 'Железный слиток', L: 'Чёрный краситель' }
    },
    {
      name: 'Спорткар',
      icon: '🏎️',
      result: 'x1',
      pattern: [
        ['I', 'I', 'I'],
        ['I', 'R', 'I'],
        ['W', 'W', 'W']
      ],
      key: { I: 'Стальная пластина', R: 'Двигатель', W: 'Колесо' }
    },
    {
      name: 'Грузовик',
      icon: '🚛',
      result: 'x1',
      pattern: [
        ['S', 'S', ' '],
        ['S', 'R', 'S'],
        ['W', 'W', 'W']
      ],
      key: { S: 'Стальная пластина', R: 'Двигатель', W: 'Колесо' }
    },
    {
      name: 'Канистра с топливом',
      icon: '⛽',
      result: 'x1',
      pattern: [
        [' ', 'I', ' '],
        ['I', 'L', 'I'],
        [' ', 'I', ' ']
      ],
      key: { I: 'Железный слиток', L: 'Ведро лавы' }
    }
  ]

  const controls = [
    { key: 'W', action: 'Газ / Ускорение', icon: '⬆️' },
    { key: 'S', action: 'Тормоз / Задний ход', icon: '⬇️' },
    { key: 'A', action: 'Поворот влево', icon: '⬅️' },
    { key: 'D', action: 'Поворот вправо', icon: '➡️' },
    { key: 'ПКМ', action: 'Сесть в машину', icon: '🖱️' },
    { key: 'Shift', action: 'Выйти из машины', icon: '🔽' },
    { key: 'ПКМ + Канистра', action: 'Заправить машину', icon: '⛽' },
    { key: 'Shift + ПКМ', action: 'Информация о машине', icon: 'ℹ️' }
  ]

  const files = [
    { path: 'src/main/java/com/carmod/CarMod.java', desc: '🔧 Главный класс мода' },
    { path: 'src/main/java/com/carmod/entity/vehicle/VehicleEntity.java', desc: '🚗 Базовый класс транспорта' },
    { path: 'src/main/java/com/carmod/entity/vehicle/CarEntity.java', desc: '🏎️ Спорткар' },
    { path: 'src/main/java/com/carmod/entity/vehicle/TruckEntity.java', desc: '🚛 Грузовик' },
    { path: 'src/main/java/com/carmod/item/ModItems.java', desc: '📦 Регистрация предметов' },
    { path: 'src/main/java/com/carmod/client/renderer/entity/CarRenderer.java', desc: '🎨 Рендерер машины' },
    { path: 'src/main/java/com/carmod/client/renderer/entity/model/CarModel.java', desc: '📐 3D модель машины' },
    { path: 'src/main/java/com/carmod/client/gui/overlay/VehicleHudOverlay.java', desc: '📊 HUD спидометра' },
    { path: 'src/main/java/com/carmod/sound/ModSounds.java', desc: '🔊 Звуки мода' },
    { path: 'src/main/resources/data/carmod/recipes/', desc: '🔨 Рецепты крафта (6 шт)' },
  ]

  return (
    <div className="min-h-screen bg-gradient-to-br from-gray-900 via-gray-800 to-gray-900 text-white">
      {/* Header */}
      <header className="relative overflow-hidden">
        <div className="absolute inset-0 bg-gradient-to-r from-red-600/20 via-purple-600/20 to-blue-600/20"></div>
        <div className="relative max-w-6xl mx-auto px-6 py-16 text-center">
          <h1 className="text-6xl font-bold mb-4 bg-gradient-to-r from-red-400 via-yellow-400 to-green-400 bg-clip-text text-transparent">
            🚗 Car Mod
          </h1>
          <p className="text-xl text-gray-300 mb-2">Мод для Minecraft 1.20.4 (Forge)</p>
          <p className="text-gray-400">Добавляет транспортные средства в Minecraft!</p>
          <div className="flex gap-4 justify-center mt-8">
            <span className="px-4 py-2 bg-green-600/30 border border-green-500/50 rounded-full text-green-300 text-sm">
              ✅ Forge 49.0.1
            </span>
            <span className="px-4 py-2 bg-blue-600/30 border border-blue-500/50 rounded-full text-blue-300 text-sm">
              📦 Minecraft 1.20.4
            </span>
            <span className="px-4 py-2 bg-purple-600/30 border border-purple-500/50 rounded-full text-purple-300 text-sm">
              🏗️ Java 17
            </span>
          </div>
        </div>
      </header>

      {/* Navigation */}
      <nav className="sticky top-0 z-50 bg-gray-900/95 backdrop-blur border-b border-gray-700">
        <div className="max-w-6xl mx-auto px-6">
          <div className="flex gap-1 overflow-x-auto py-3">
            {[
              { id: 'overview', label: '📋 Обзор' },
              { id: 'vehicles', label: '🚗 Транспорт' },
              { id: 'crafting', label: '🔨 Крафт' },
              { id: 'controls', label: '🎮 Управление' },
              { id: 'structure', label: '📁 Структура' },
              { id: 'install', label: '📥 Установка' }
            ].map(tab => (
              <button
                key={tab.id}
                onClick={() => setActiveTab(tab.id)}
                className={`px-4 py-2 rounded-lg whitespace-nowrap transition-all ${
                  activeTab === tab.id
                    ? 'bg-gradient-to-r from-red-500 to-purple-500 text-white shadow-lg'
                    : 'text-gray-400 hover:text-white hover:bg-gray-800'
                }`}
              >
                {tab.label}
              </button>
            ))}
          </div>
        </div>
      </nav>

      {/* Content */}
      <main className="max-w-6xl mx-auto px-6 py-12">
        {/* Overview */}
        {activeTab === 'overview' && (
          <div className="space-y-8">
            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <h2 className="text-3xl font-bold mb-6">🎮 Возможности мода</h2>
              <div className="grid md:grid-cols-2 gap-6">
                <div className="bg-gray-700/30 rounded-xl p-6 border border-gray-600">
                  <h3 className="text-xl font-semibold mb-3 text-red-400">🚗 Транспорт</h3>
                  <ul className="space-y-2 text-gray-300">
                    <li>• Спорткар — быстрый и манёвренный</li>
                    <li>• Грузовик — прочный и вместительный</li>
                    <li>• Реалистичная физика движения</li>
                    <li>• Вращающиеся колёса</li>
                  </ul>
                </div>
                <div className="bg-gray-700/30 rounded-xl p-6 border border-gray-600">
                  <h3 className="text-xl font-semibold mb-3 text-blue-400">⛽ Механики</h3>
                  <ul className="space-y-2 text-gray-300">
                    <li>• Система топлива</li>
                    <li>• Прочность транспорта</li>
                    <li>• HUD со спидометром</li>
                    <li>• Выпадение предметов при разрушении</li>
                  </ul>
                </div>
                <div className="bg-gray-700/30 rounded-xl p-6 border border-gray-600">
                  <h3 className="text-xl font-semibold mb-3 text-green-400">🔨 Крафт</h3>
                  <ul className="space-y-2 text-gray-300">
                    <li>• 6 уникальных рецептов</li>
                    <li>• Компоненты: двигатель, колёса, сталь</li>
                    <li>• Канистра с топливом</li>
                    <li>• Яйца призыва транспорта</li>
                  </ul>
                </div>
                <div className="bg-gray-700/30 rounded-xl p-6 border border-gray-600">
                  <h3 className="text-xl font-semibold mb-3 text-yellow-400">🔊 Звуки</h3>
                  <ul className="space-y-2 text-gray-300">
                    <li>• Звук двигателя</li>
                    <li>• Звук ускорения</li>
                    <li>• Сигнал (горн)</li>
                    <li>• Торможение и столкновения</li>
                  </ul>
                </div>
              </div>
            </div>

            <div className="bg-gradient-to-r from-red-900/30 to-purple-900/30 rounded-2xl p-8 border border-red-700/30">
              <h2 className="text-2xl font-bold mb-4">📊 Статистика мода</h2>
              <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
                <div className="text-center">
                  <div className="text-3xl font-bold text-red-400">2</div>
                  <div className="text-gray-400 text-sm">Транспорта</div>
                </div>
                <div className="text-center">
                  <div className="text-3xl font-bold text-blue-400">6</div>
                  <div className="text-gray-400 text-sm">Предметов</div>
                </div>
                <div className="text-center">
                  <div className="text-3xl font-bold text-green-400">6</div>
                  <div className="text-gray-400 text-sm">Рецептов</div>
                </div>
                <div className="text-center">
                  <div className="text-3xl font-bold text-yellow-400">6</div>
                  <div className="text-gray-400 text-sm">Звуков</div>
                </div>
              </div>
            </div>
          </div>
        )}

        {/* Vehicles */}
        {activeTab === 'vehicles' && (
          <div className="space-y-8">
            <h2 className="text-3xl font-bold text-center mb-8">🚗 Транспортные средства</h2>
            {vehicles.map((vehicle, idx) => (
              <div key={idx} className={`bg-gradient-to-r ${vehicle.color} rounded-2xl p-1`}>
                <div className="bg-gray-900 rounded-xl p-8">
                  <h3 className="text-2xl font-bold mb-4">{vehicle.name}</h3>
                  <p className="text-gray-300 mb-6">{vehicle.description}</p>
                  <div className="grid grid-cols-2 md:grid-cols-4 gap-4">
                    <div className="bg-gray-800 rounded-lg p-4 text-center">
                      <div className="text-2xl mb-1">💨</div>
                      <div className="text-sm text-gray-400">Скорость</div>
                      <div className="font-bold text-white">{vehicle.speed}</div>
                    </div>
                    <div className="bg-gray-800 rounded-lg p-4 text-center">
                      <div className="text-2xl mb-1">⛽</div>
                      <div className="text-sm text-gray-400">Бак</div>
                      <div className="font-bold text-white">{vehicle.fuel} л</div>
                    </div>
                    <div className="bg-gray-800 rounded-lg p-4 text-center">
                      <div className="text-2xl mb-1">❤️</div>
                      <div className="text-sm text-gray-400">Здоровье</div>
                      <div className="font-bold text-white">{vehicle.health}</div>
                    </div>
                    <div className="bg-gray-800 rounded-lg p-4 text-center">
                      <div className="text-2xl mb-1">📉</div>
                      <div className="text-sm text-gray-400">Расход</div>
                      <div className="font-bold text-white">{vehicle.consumption}</div>
                    </div>
                  </div>
                </div>
              </div>
            ))}
          </div>
        )}

        {/* Crafting */}
        {activeTab === 'crafting' && (
          <div className="space-y-6">
            <h2 className="text-3xl font-bold text-center mb-8">🔨 Рецепты крафта</h2>
            <div className="grid md:grid-cols-2 gap-6">
              {recipes.map((recipe, idx) => (
                <div
                  key={idx}
                  className="bg-gray-800/50 rounded-xl border border-gray-700 overflow-hidden cursor-pointer hover:border-gray-500 transition-all"
                  onClick={() => setExpandedRecipe(expandedRecipe === recipe.name ? null : recipe.name)}
                >
                  <div className="p-6">
                    <div className="flex items-center justify-between mb-4">
                      <h3 className="text-xl font-bold flex items-center gap-2">
                        <span className="text-2xl">{recipe.icon}</span>
                        {recipe.name}
                      </h3>
                      <span className="text-green-400 font-mono">{recipe.result}</span>
                    </div>
                    
                    {/* Crafting Grid */}
                    <div className="bg-gray-900 rounded-lg p-4 inline-block">
                      <div className="grid grid-cols-3 gap-1">
                        {recipe.pattern.flat().map((cell, i) => (
                          <div
                            key={i}
                            className={`w-10 h-10 rounded flex items-center justify-center text-sm font-bold ${
                              cell === ' '
                                ? 'bg-gray-800'
                                : 'bg-amber-900/50 border border-amber-600/50 text-amber-300'
                            }`}
                          >
                            {cell !== ' ' ? cell : ''}
                          </div>
                        ))}
                      </div>
                    </div>

                    {/* Key */}
                    {expandedRecipe === recipe.name && (
                      <div className="mt-4 pt-4 border-t border-gray-700">
                        <div className="space-y-1">
                          {Object.entries(recipe.key).map(([key, value]) => (
                            <div key={key} className="flex items-center gap-2 text-sm">
                              <span className="w-6 h-6 bg-amber-900/50 border border-amber-600/50 rounded flex items-center justify-center text-amber-300 font-bold">
                                {key}
                              </span>
                              <span className="text-gray-300">= {value}</span>
                            </div>
                          ))}
                        </div>
                      </div>
                    )}
                  </div>
                </div>
              ))}
            </div>
          </div>
        )}

        {/* Controls */}
        {activeTab === 'controls' && (
          <div className="space-y-6">
            <h2 className="text-3xl font-bold text-center mb-8">🎮 Управление</h2>
            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <div className="grid md:grid-cols-2 gap-4">
                {controls.map((control, idx) => (
                  <div key={idx} className="flex items-center gap-4 bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                    <span className="text-2xl">{control.icon}</span>
                    <div>
                      <div className="font-mono bg-gray-900 px-3 py-1 rounded text-yellow-400 inline-block text-sm">
                        {control.key}
                      </div>
                      <div className="text-gray-300 mt-1">{control.action}</div>
                    </div>
                  </div>
                ))}
              </div>
            </div>

            <div className="bg-yellow-900/20 rounded-xl p-6 border border-yellow-700/30">
              <h3 className="text-xl font-bold text-yellow-400 mb-3">💡 Советы</h3>
              <ul className="space-y-2 text-gray-300">
                <li>• Следите за уровнем топлива — без бензина машина остановится!</li>
                <li>• Используйте канистру с топливом (ПКМ по машине) для заправки</li>
                <li>• Зажмите Shift при взгляде на машину для просмотра информации</li>
                <li>• При уничтожении машины выпадают материалы для ремонта</li>
                <li>• Грузовик прочнее, но медленнее — выбирайте по ситуации!</li>
              </ul>
            </div>
          </div>
        )}

        {/* Structure */}
        {activeTab === 'structure' && (
          <div className="space-y-6">
            <h2 className="text-3xl font-bold text-center mb-8">📁 Структура проекта</h2>
            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <div className="font-mono text-sm space-y-2">
                <div className="text-yellow-400">minecraft-car-mod/</div>
                <div className="ml-4 text-gray-300">├── build.gradle <span className="text-gray-500">— Конфигурация сборки</span></div>
                <div className="ml-4 text-gray-300">├── gradle.properties <span className="text-gray-500">— Свойства</span></div>
                <div className="ml-4 text-gray-300">├── settings.gradle <span className="text-gray-500">— Настройки Gradle</span></div>
                <div className="ml-4 text-gray-300">├── README.md <span className="text-gray-500">— Документация</span></div>
                <div className="ml-4 text-gray-300">└── src/main/</div>
                <div className="ml-8 text-gray-300">├── java/com/carmod/</div>
                {files.map((file, idx) => (
                  <div key={idx} className="ml-12 text-gray-400">
                    │   ├── <span className="text-green-400">{file.path.split('/').pop()}</span>
                    <span className="text-gray-500"> — {file.desc}</span>
                  </div>
                ))}
                <div className="ml-8 text-gray-300">└── resources/</div>
                <div className="ml-12 text-gray-400">│   ├── META-INF/mods.toml</div>
                <div className="ml-12 text-gray-400">│   ├── assets/carmod/ (модели, текстуры, языки)</div>
                <div className="ml-12 text-gray-400">│   └── data/carmod/ (рецепты, теги)</div>
              </div>
            </div>

            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <h3 className="text-xl font-bold mb-4">📊 Архитектура мода</h3>
              <div className="grid md:grid-cols-3 gap-4">
                <div className="bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                  <h4 className="font-bold text-red-400 mb-2">🏗️ Entity Layer</h4>
                  <p className="text-sm text-gray-400">VehicleEntity → CarEntity / TruckEntity</p>
                  <p className="text-sm text-gray-400">Физика, управление, топливо</p>
                </div>
                <div className="bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                  <h4 className="font-bold text-blue-400 mb-2">🎨 Render Layer</h4>
                  <p className="text-sm text-gray-400">CarModel / TruckModel (3D)</p>
                  <p className="text-sm text-gray-400">CarRenderer / TruckRenderer</p>
                </div>
                <div className="bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                  <h4 className="font-bold text-green-400 mb-2">📦 Item Layer</h4>
                  <p className="text-sm text-gray-400">Spawn Items, Fuel, Parts</p>
                  <p className="text-sm text-gray-400">Крафт и взаимодействие</p>
                </div>
              </div>
            </div>
          </div>
        )}

        {/* Install */}
        {activeTab === 'install' && (
          <div className="space-y-6">
            <h2 className="text-3xl font-bold text-center mb-8">📥 Установка и сборка</h2>
            
            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <h3 className="text-xl font-bold mb-4">⚡ Быстрая сборка</h3>
              <div className="bg-gray-900 rounded-lg p-4 font-mono text-sm space-y-1">
                <div className="text-gray-500"># Перейти в директорию мода</div>
                <div className="text-green-400">cd minecraft-car-mod</div>
                <div className="text-gray-500 mt-2"># Собрать мод</div>
                <div className="text-green-400">./gradlew build</div>
                <div className="text-gray-500 mt-2"># Запустить клиент для тестирования</div>
                <div className="text-green-400">./gradlew runClient</div>
                <div className="text-gray-500 mt-2"># Готовый .jar будет в build/libs/</div>
              </div>
            </div>

            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <h3 className="text-xl font-bold mb-4">📋 Требования</h3>
              <div className="grid md:grid-cols-2 gap-4">
                <div className="bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                  <h4 className="font-bold text-yellow-400 mb-2">Для сборки</h4>
                  <ul className="space-y-1 text-sm text-gray-300">
                    <li>• Java Development Kit 17+</li>
                    <li>• Gradle 8.x (включён wrapper)</li>
                    <li>• Интернет (для загрузки зависимостей)</li>
                  </ul>
                </div>
                <div className="bg-gray-700/30 rounded-lg p-4 border border-gray-600">
                  <h4 className="font-bold text-yellow-400 mb-2">Для игры</h4>
                  <ul className="space-y-1 text-sm text-gray-300">
                    <li>• Minecraft 1.20.4</li>
                    <li>• Minecraft Forge 49.0.1+</li>
                    <li>• Java Runtime 17+</li>
                  </ul>
                </div>
              </div>
            </div>

            <div className="bg-gray-800/50 rounded-2xl p-8 border border-gray-700">
              <h3 className="text-xl font-bold mb-4">🎮 Установка в Minecraft</h3>
              <div className="space-y-4">
                <div className="flex items-start gap-4">
                  <span className="w-8 h-8 bg-red-600 rounded-full flex items-center justify-center font-bold text-sm shrink-0">1</span>
                  <div>
                    <p className="text-gray-300">Установите <strong>Minecraft Forge</strong> для версии 1.20.4</p>
                    <p className="text-sm text-gray-500">Скачайте с files.minecraftforge.net</p>
                  </div>
                </div>
                <div className="flex items-start gap-4">
                  <span className="w-8 h-8 bg-red-600 rounded-full flex items-center justify-center font-bold text-sm shrink-0">2</span>
                  <div>
                    <p className="text-gray-300">Скопируйте <code className="bg-gray-700 px-2 py-0.5 rounded">carmod-1.0.0.jar</code> в папку <code className="bg-gray-700 px-2 py-0.5 rounded">.minecraft/mods/</code></p>
                  </div>
                </div>
                <div className="flex items-start gap-4">
                  <span className="w-8 h-8 bg-red-600 rounded-full flex items-center justify-center font-bold text-sm shrink-0">3</span>
                  <div>
                    <p className="text-gray-300">Запустите Minecraft с профилем <strong>Forge</strong></p>
                    <p className="text-sm text-gray-500">Мод загрузится автоматически</p>
                  </div>
                </div>
              </div>
            </div>
          </div>
        )}
      </main>

      {/* Footer */}
      <footer className="border-t border-gray-700 py-8">
        <div className="max-w-6xl mx-auto px-6 text-center text-gray-500">
          <p>🚗 Car Mod v1.0.0 | Minecraft 1.20.4 | Forge 49.0.1</p>
          <p className="mt-2 text-sm">Создано с ❤️ для Minecraft сообщества</p>
        </div>
      </footer>
    </div>
  )
}

export default App

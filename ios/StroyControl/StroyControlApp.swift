import SwiftUI

@main
struct StroyControlApp: App {
    var body: some Scene {
        WindowGroup {
            DashboardView()
                .preferredColorScheme(.dark)
        }
    }
}

struct DashboardView: View {
    private let sections: [(String, String, String)] = [
        ("Объекты", "Строительные площадки и этапы", "building.2"),
        ("Сотрудники", "Команда и контакты", "person.2"),
        ("Задачи", "Поручения и сроки", "checklist"),
        ("Финансы", "Доходы и расходы", "chart.line.uptrend.xyaxis"),
        ("Закупки", "Материалы и поставщики", "shippingbox"),
        ("Документы", "Договоры, акты и сметы", "doc.text"),
        ("Фотоотчёты", "Ход работ на объектах", "camera"),
        ("Аналитика", "Показатели компании", "chart.bar")
    ]
    @State private var selected: String?

    private let ink = Color(red: 21/255, green: 25/255, blue: 31/255)
    private let panel = Color(red: 34/255, green: 40/255, blue: 50/255)
    private let gold = Color(red: 224/255, green: 166/255, blue: 66/255)

    var body: some View {
        NavigationStack {
            ScrollView {
                VStack(alignment: .leading, spacing: 20) {
                    Text("STROY CONTROL")
                        .font(.caption.bold())
                        .tracking(2)
                        .foregroundStyle(gold)
                    Text(selected ?? "Панель директора")
                        .font(.largeTitle.bold())
                    Text(selected == nil ? "Управление компанией в одном месте" : "Раздел подготовлен к наполнению функциями")
                        .foregroundStyle(.white.opacity(0.65))
                    if selected == nil {
                        VStack(alignment: .leading, spacing: 8) {
                            Text("Рабочее пространство")
                                .font(.caption)
                                .foregroundStyle(.white.opacity(0.6))
                            Text("Всё под контролем")
                                .font(.title2.bold())
                            Text("Добавляйте объекты, назначайте задачи и отслеживайте расходы.")
                                .foregroundStyle(.white.opacity(0.65))
                        }
                        .padding(18)
                        .frame(maxWidth: .infinity, alignment: .leading)
                        .background(panel, in: RoundedRectangle(cornerRadius: 20))
                        LazyVGrid(columns: [GridItem(.flexible()), GridItem(.flexible())], spacing: 12) {
                            ForEach(sections, id: \.0) { item in
                                Button { selected = item.0 } label: {
                                    VStack(alignment: .leading, spacing: 10) {
                                        Image(systemName: item.2).font(.title2).foregroundStyle(gold)
                                        Text(item.0).font(.headline).foregroundStyle(.white)
                                        Text(item.1).font(.caption).foregroundStyle(.white.opacity(0.65))
                                        Spacer(minLength: 0)
                                    }
                                    .frame(maxWidth: .infinity, minHeight: 105, alignment: .leading)
                                    .padding(15)
                                    .background(panel, in: RoundedRectangle(cornerRadius: 18))
                                }
                                .buttonStyle(.plain)
                            }
                        }
                    } else {
                        VStack(alignment: .leading, spacing: 10) {
                            Text("Раздел «\(selected!)»").font(.headline)
                            Text("Следующий этап: локальная база данных, создание и редактирование записей, поиск и фильтры.")
                                .foregroundStyle(.white.opacity(0.65))
                        }
                        .padding(18)
                        .frame(maxWidth: .infinity, alignment: .leading)
                        .background(panel, in: RoundedRectangle(cornerRadius: 18))
                        Button("← На главную") { selected = nil }
                            .foregroundStyle(gold)
                    }
                }
                .padding(20)
            }
            .background(ink.ignoresSafeArea())
            .toolbar(.hidden, for: .navigationBar)
        }
        .tint(gold)
    }
}

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.*;
import java.util.List;
class Club {
    String name;
    String manager;
    String location;
    List<String> branches;

    public Club(String name, String manager, String location, List<String> branches) {
        this.name = name;
        this.manager = manager;
        this.location = location;
        this.branches = branches;
    }
}
class Sport {
    int id;
    String name;
    String time;
    String day;
    int numberOfTeams; // الحقل الجديد المطلوب

    public Sport(int id, String name, String time, String day, int numberOfTeams) {
        this.id = id;
        this.name = name;
        this.time = time;
        this.day = day;
        this.numberOfTeams = numberOfTeams;


}@Override
public String toString() {
    return name; // ده بيجبر الجافا تعرض اسم اللعبة بدل الكود
}
    }


class Member {
    int id; String name; int age; String phone; int children;
    List<Sport> registeredSports = new ArrayList<>();
    public Member(int id, String name, int age, String phone, int children) {
        this.id = id; this.name = name; this.age = age; this.phone = phone; this.children = children;
    }
}

public class ClubSystem extends JFrame {
    List<Member> allMembers = new ArrayList<>();
    List<Sport> sportsList = new ArrayList<>();
    CardLayout cardLayout = new CardLayout();
    JPanel cardPanel = new JPanel(cardLayout);
    List<Club> allClubs = new ArrayList<>();
    DefaultTableModel staffTableModel, sportsTableModel;
    DefaultTableModel swimModel, footModel, basketModel;
    DefaultTableModel clubsTableModel;
    
    public ClubSystem() {
        initData(); 
        setupGUI(); 
        setTitle("Smart Club Management System 2026");
        setSize(1100, 800);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        add(cardPanel);
        setVisible(true);
    }

    private void initData() {
        
allClubs.add(new Club("Discovery Capital", "Eng. Mohamed Hassan", "New Capital", Arrays.asList("Branch A")));
allClubs.add(new Club("Al Galala Club", "Dr. Ahmed Ali", "Galala City", Arrays.asList("Branch B")));
allClubs.add(new Club("Zayed Discovery", "Eng. Sara Ahmed", "Sheikh Zayed", Arrays.asList("Branch C")));

        allMembers.add(new Member(101, "Sara", 19, "01222", 0));
        allMembers.add(new Member(102, "Judy", 19, "01555", 0));
        allMembers.add(new Member(103, "Mona", 23, "01599", 3));
        allMembers.add(new Member(104, "Omar", 20, "01277", 0));
        allMembers.add(new Member(105, "Ahmed", 20, "01011", 0));
        allMembers.add(new Member(106, "Hana", 21, "01211", 1));
        allMembers.add(new Member(107, "Nour", 19, "01188", 0));
        allMembers.add(new Member(108, "Laila", 22, "01066", 2));
        allMembers.add(new Member(109, "Yassin", 21, "01133", 1));
        allMembers.add(new Member(110, "Ziad", 20, "01000", 0));

       sportsList.add(new Sport(1, "Swimming", "10:00 AM", "Sunday", 4));
        sportsList.add(new Sport(2, "Football", "12:00 PM", "Monday", 10));
        sportsList.add(new Sport(3, "Basketball", "04:00 PM", "Thursday", 6));

        allMembers.get(0).registeredSports.addAll(Arrays.asList(
        sportsList.get(0),
        sportsList.get(1),
        sportsList.get(2)
));

allMembers.get(1).registeredSports.addAll(Arrays.asList(
        sportsList.get(0),
        sportsList.get(2)
));

allMembers.get(7).registeredSports.addAll(Arrays.asList(
        sportsList.get(0),
        sportsList.get(1)
));
    }

    private void setupGUI() {
        JPanel landing = new JPanel(new GridBagLayout());
        landing.setBackground(new Color(200, 230, 255));
        JButton btnStaff = createStyledButton("Staff Portal (Manager)", Color.RED);
        JButton btnCust = createStyledButton("Customer Portal", Color.GREEN);
        landing.add(btnStaff); landing.add(btnCust);

        JPanel staff = new JPanel(new BorderLayout());
        staff.setBackground(new Color(230, 245, 255));
        JPanel clubInfoPanel = new JPanel(new GridLayout(2, 2));
clubInfoPanel.setBorder(BorderFactory.createTitledBorder("Club Information"));

JLabel lblClubName = new JLabel("Main Club: " + allClubs.get(0).name);
clubInfoPanel.add(lblClubName);
clubInfoPanel.add(new JLabel("Manager: " + allClubs.get(0).manager));
clubInfoPanel.add(new JLabel("Location: " + allClubs.get(0).location));

staff.add(clubInfoPanel, BorderLayout.NORTH);
        staffTableModel = new DefaultTableModel(new String[]{"ID", "Name", "Age", "Phone", "Children"}, 0);
        clubsTableModel = new DefaultTableModel(
    new String[]{"Club Name", "Manager", "Location", "Branches"}, 0
);

JPanel clubsPanel = new JPanel(new BorderLayout());
clubsPanel.setBorder(BorderFactory.createTitledBorder("Clubs List"));
clubsPanel.add(new JScrollPane(new JTable(clubsTableModel)));

        swimModel = new DefaultTableModel(new String[]{"ID", "Name", "Age"}, 0);
        footModel = new DefaultTableModel(new String[]{"ID", "Name", "Age"}, 0);
        basketModel = new DefaultTableModel(new String[]{"ID", "Name", "Age"}, 0);

        JPanel sportsRow = new JPanel(new GridLayout(1, 3, 10, 0));
        sportsRow.add(createTablePanel("Swimming", swimModel));
        sportsRow.add(createTablePanel("Football", footModel));
        sportsRow.add(createTablePanel("Basketball", basketModel));

        JPanel staffCenter = new JPanel(new BorderLayout());
        staffCenter.add(new JScrollPane(new JTable(staffTableModel)), BorderLayout.NORTH);
        staffCenter.add(sportsRow, BorderLayout.CENTER);

        JPanel sControls = new JPanel();
        JButton btnAdd = createStyledButton("Add Member", Color.BLUE);
        JButton btnRegisterSport = createStyledButton("Register in Sport", new Color(128, 0, 128));
        JButton btnSort = createStyledButton("Sort ID (Quick)", Color.MAGENTA);
        
        // --- الأزرار الجديدة ---
        JButton btnSortAge = createStyledButton("Sort Age (Selection)", Color.PINK);
        JButton btnSortSports = createStyledButton("Sort Sports by Name (Merge)", new Color(0, 153, 153));
        
        JButton btnSearchStaff = createStyledButton("Deep Search (ID)", Color.ORANGE);
        JButton btnBack1 = createStyledButton("Logout", Color.DARK_GRAY);
        
        JButton btnSortMemberName =
        createStyledButton("Sort Members by Name (Merge)", new Color(0, 120, 180));

        sControls.add(btnAdd); sControls.add(btnRegisterSport); sControls.add(btnSort); 
        sControls.add(btnSortAge); sControls.add(btnSortSports); // إضافة الأزرار للواجهة
        sControls.add(btnSearchStaff); sControls.add(btnBack1); sControls.add(btnSortMemberName);

        btnSortMemberName.addActionListener(e -> {
            mergeSortByName(allMembers);
           refreshStaffData();
    JOptionPane.showMessageDialog(this,
            "Members sorted alphabetically using Merge Sort");
});
        // --- برمجة زرار ترتيب الرياضات باستخدام Merge Sort ---
    btnSortSports.addActionListener(e -> {
    if (sportsList != null && !sportsList.isEmpty()) {
        mergeSortSports(sportsList);   // ← Merge Sort الحقيقي
        refreshCustomerData();         // تحديث جدول الرياضات
        JOptionPane.showMessageDialog(this,
                "Sports Sorted by Name using Merge Sort!");
    } else {
        JOptionPane.showMessageDialog(this,
                "No sports available to sort!");
    }
});

staff.add(clubsPanel, BorderLayout.WEST);

        staff.add(staffCenter, BorderLayout.CENTER);
        staff.add(sControls, BorderLayout.SOUTH);

        JPanel cust = new JPanel(new BorderLayout());
        cust.setBackground(new Color(200, 230, 255));
        sportsTableModel = new DefaultTableModel(new String[]{"Sport", "Time", "Day", "Spots Left"}, 0);
        
        JPanel custTop = new JPanel();
        JTextField searchField = new JTextField(10);
        JButton btnSearchCust = createStyledButton("My Profile Search", Color.ORANGE);
        JButton btnSearchName = createStyledButton("Search by Name (Linear)", new Color(255, 140, 0));
        
        custTop.add(new JLabel("Enter ID/Name:")); custTop.add(searchField); 
        custTop.add(btnSearchCust); custTop.add(btnSearchName);
        // --- إضافة زرار الخريطة في الـ Customer Portal ---
JButton btnOpenMap = createStyledButton("Smart Path Finder (Dijkstra)", new Color(0, 153, 76));
custTop.add(btnOpenMap);

// --- تصحيح زرار الخريطة في الـ Customer Portal ---
        btnOpenMap.addActionListener(e -> {
            JFrame mapFrame = new JFrame("Club Intelligent Navigation (Dijkstra)");
            ClubMapPanel mapPanel = new ClubMapPanel(); 
            
            JPanel toolBar = new JPanel();
            toolBar.setBackground(new Color(200, 230, 255));
            
            String[] locations = {"Main Gate", "Swimming Pool", "Football Field", "Basketball Court", "Gym & Spa", "Cafeteria"};
            JComboBox<String> fromBox = new JComboBox<>(locations);
            JComboBox<String> toBox = new JComboBox<>(locations);
            JButton btnGo = new JButton("Show Shortest Path");
            
            btnGo.addActionListener(ex -> {
                String start = fromBox.getSelectedItem().toString();
                String end = toBox.getSelectedItem().toString();
                mapPanel.calculateDijkstra(start, end); 
            });
            
            toolBar.add(new JLabel("From:")); toolBar.add(fromBox);
            toolBar.add(new JLabel("To:")); toolBar.add(toBox);
            toolBar.add(btnGo);
            
            mapFrame.setLayout(new BorderLayout());
            mapFrame.add(mapPanel, BorderLayout.CENTER);
            mapFrame.add(toolBar, BorderLayout.NORTH);
            mapFrame.setSize(800, 700);
            mapFrame.setLocationRelativeTo(null);
            mapFrame.setVisible(true);
        });

        JButton btnBack2 = createStyledButton("Back to Main", Color.GRAY);
        cust.add(new JScrollPane(new JTable(sportsTableModel)), BorderLayout.CENTER);
        cust.add(custTop, BorderLayout.NORTH);
        cust.add(btnBack2, BorderLayout.SOUTH);

        cardPanel.add(landing, "Home");
        cardPanel.add(staff, "Staff");
        cardPanel.add(cust, "Cust");

        // ACTIONS
        btnStaff.addActionListener(e -> {
            String pass = JOptionPane.showInputDialog(this, "Enter Password (2026):");
            if("2026".equals(pass)) { cardLayout.show(cardPanel, "Staff"); refreshStaffData(); }
            else JOptionPane.showMessageDialog(this, "Access Denied!");
        });

        btnCust.addActionListener(e -> { cardLayout.show(cardPanel, "Cust"); refreshCustomerData(); });
        btnBack1.addActionListener(e -> cardLayout.show(cardPanel, "Home"));
        btnBack2.addActionListener(e -> cardLayout.show(cardPanel, "Home"));

        btnAdd.addActionListener(e -> openAddMemberDialog());
        btnRegisterSport.addActionListener(e -> openAssignSportDialog());

        btnSort.addActionListener(e -> {
            quickSort(allMembers, 0, allMembers.size()-1);
            refreshStaffData();
            JOptionPane.showMessageDialog(this, "Sorted by ID using Quick Sort!");
        });

        // --- أكشن الترتيب بالسن ---
       btnSortAge.setText("Sort Clubs (Selection)"); // تغيير اسم الزرار عشان يناسب الوظيفة الجديدة
        btnSortAge.setText("Sort Clubs (Selection)"); // تغيير اسم الزرار عشان يناسب الوظيفة الجديدة
        btnSortAge.addActionListener(e -> {
         selectionSortClubs(allClubs);
         refreshStaffData();
        JOptionPane.showMessageDialog(this, "Clubs Sorted by Name!");
        
            
            // ترتيب القائمة كلها
lblClubName.setText("Main Club: " + allClubs.get(0).name); // تحديث الاسم في الواجهة

// بناء نص بأسماء الأندية المترتبة لعرضها
StringBuilder sb = new StringBuilder("Clubs Sorted:\n");
for(Club c : allClubs) sb.append("- ").append(c.name).append("\n");
JOptionPane.showMessageDialog(this, sb.toString());
        });

        btnSearchCust.addActionListener(e -> {
            try {
                Member m = binarySearch(Integer.parseInt(searchField.getText())); 
                if(m != null) JOptionPane.showMessageDialog(this, "Member: " + m.name + "\nSports: " + m.registeredSports);
                else JOptionPane.showMessageDialog(this, "Not Found");
            } catch(Exception ex) { JOptionPane.showMessageDialog(this, "Invalid ID"); }
        });

       btnSearchName.addActionListener(e -> {
    String input = searchField.getText();
    if(!input.isEmpty()) {
        // هنا هنستخدم الدالة اللي تحتها خط أصفر عشان نشيل الخط
        Club c = searchClubByName(input); 
        
        if(c != null) {
            // لو المستخدم كتب اسم النادي (Discovery Clubs) تطلع رسالة النادي
            JOptionPane.showMessageDialog(this, "Welcome to our Club!\nName: " + c.name + "\nLocation: " + c.location);
        } else {
            // لو مش اسم نادي، يروح يدور في الأعضاء كالعادة
            Member m = linearSearchByName(input);
            if(m != null) {
                JOptionPane.showMessageDialog(this, "Member Found!\nID: " + m.id + "\nName: " + m.name + "\nSports: " + m.registeredSports);
            } else {
                JOptionPane.showMessageDialog(this, "Name Not Found in Members or Clubs");
            }
        }
    } else {
        JOptionPane.showMessageDialog(this, "Please enter a name to search");
    }
});

        btnSearchStaff.addActionListener(e -> {
            String idStr = JOptionPane.showInputDialog("Enter ID for Deep Search:");
            if(idStr != null) {
                Member m = binarySearch(Integer.parseInt(idStr));
                if(m != null) JOptionPane.showMessageDialog(this, "Details for " + m.name + ":\nAge: " + m.age + "\nPhone: " + m.phone + "\nSports: " + m.registeredSports);
            }
        });

    }


    private JPanel createTablePanel(String title, DefaultTableModel model) {
        JPanel p = new JPanel(new BorderLayout());
        p.setBorder(BorderFactory.createTitledBorder(title));
        p.add(new JScrollPane(new JTable(model)));
        return p;
    }

    private void openAddMemberDialog() {
        JTextField fId = new JTextField(); JTextField fName = new JTextField();
        JTextField fAge = new JTextField(); JTextField fPhone = new JTextField();
        JTextField fChild = new JTextField();
        Object[] fields = {"ID:", fId, "Name:", fName, "Age:", fAge, "Phone:", fPhone, "Children:", fChild};
        int result = JOptionPane.showConfirmDialog(null, fields, "Add New Member", JOptionPane.OK_CANCEL_OPTION);
        if (result == JOptionPane.OK_OPTION) {
            try {
                allMembers.add(new Member(Integer.parseInt(fId.getText()), fName.getText(), 
                           Integer.parseInt(fAge.getText()), fPhone.getText(), Integer.parseInt(fChild.getText())));
                refreshStaffData();
                JOptionPane.showMessageDialog(this, "Member Added Successfully!");
            } catch (Exception ex) { JOptionPane.showMessageDialog(this, "Error in inputs!"); }
        }
    }

    private void openAssignSportDialog() {
        String idStr = JOptionPane.showInputDialog("Enter Member ID to Register:");
        if (idStr == null) return;
        String[] sportNames = sportsList.stream()
        .map(s -> s.name)
        .toArray(String[]::new);

String sport = (String) JOptionPane.showInputDialog(
        null,
        "Select Sport:",
        "Registration",
        JOptionPane.QUESTION_MESSAGE,
        null,
        sportNames,
        sportNames[0]
);
        
        Member m = binarySearch(Integer.parseInt(idStr));
        Sport selectedSport = null;

for (Sport s : sportsList) {
    if (s.name.equals(sport)) {
        selectedSport = s;
        break;
    }
}

if (m != null && selectedSport != null) {

    boolean exists = false;

    for (Sport s : m.registeredSports) {
        if (s.name.equals(selectedSport.name)) {
            exists = true;
            break;
        }
    }

    if (!exists) {
        m.registeredSports.add(selectedSport);  // 👈 هنا الإضافة الحقيقية
        refreshStaffData();
        JOptionPane.showMessageDialog(null,
                m.name + " added to " + selectedSport.name);
    } else {
        JOptionPane.showMessageDialog(null, "Already Registered!");
    }

} else {
    JOptionPane.showMessageDialog(null, "Member Not Found!");
}
        

       
    }

    // --- QUICK SORT (ID) ---
    private void quickSort(List<Member> list, int low, int high) {
        if (low < high) {
            int pi = partition(list, low, high);
            quickSort(list, low, pi - 1); quickSort(list, pi + 1, high);
        }
    }

    private int partition(List<Member> list, int low, int high) {
        int pivot = list.get(high).id;
        int i = low - 1;
        for (int j = low; j < high; j++) {
            if (list.get(j).id < pivot) { i++; Collections.swap(list, i, j); }
        }
        Collections.swap(list, i + 1, high);
        return i + 1;
    }

    // 1. ترتيب الأندية بالاسم (Selection Sort) - مطلوب في ورقة الدكتورة
    private void selectionSortClubs(List<Club> list) {
        for (int i = 0; i < list.size() - 1; i++) {
            int minIdx = i;
            for (int j = i + 1; j < list.size(); j++) {
                if (list.get(j).name.compareToIgnoreCase(list.get(minIdx).name) < 0) {
                    minIdx = j;
                }
            }
            Collections.swap(list, minIdx, i);
        }
    }

    // 2. ترتيب الرياضات بالاسم (Merge Sort) - مطلوب في ورقة الدكتورة
    private void mergeSortSports(List<Sport> list) {
        if (list.size() <= 1) return;
        int mid = list.size() / 2;
        List<Sport> left = new ArrayList<>(list.subList(0, mid));
        List<Sport> right = new ArrayList<>(list.subList(mid, list.size()));
        
        mergeSortSports(left);
        mergeSortSports(right);
        
        int i = 0, j = 0, k = 0;
        while (i < left.size() && j < right.size()) {
            if (left.get(i).name.compareToIgnoreCase(right.get(j).name) <= 0) {
                list.set(k++, left.get(i++));
            } else {
                list.set(k++, right.get(j++));
            }
        }
        while (i < left.size()) list.set(k++, left.get(i++));
        while (j < right.size()) list.set(k++, right.get(j++));
    }
// دالة ترتيب الأعضاء بالاسم باستخدام Merge Sort (التعديل المطلوب لسطر 162)
 private void mergeSortByName(List<Member> list) {
 if (list.size() <= 1) return;
    
    int mid = list.size() / 2;
    List<Member> left = new ArrayList<>(list.subList(0, mid));
    List<Member> right = new ArrayList<>(list.subList(mid, list.size()));
    
    mergeSortByName(left);
    mergeSortByName(right);
    
    int i = 0, j = 0, k = 0;
    while (i < left.size() && j < right.size()) {
        // بنقارن الأسماء (ignore case) عشان الترتيب الأبجدي يطلع صح
        if (left.get(i).name.compareToIgnoreCase(right.get(j).name) <= 0) {
            list.set(k++, left.get(i++));
        } else {
            list.set(k++, right.get(j++));
        }
    }
    while (i < left.size()) list.set(k++, left.get(i++));
    while (j < right.size()) list.set(k++, right.get(j++));
}


    // 1. البحث الثنائي عن العضو (Binary Search) - مطلوب في Topic 4 
    private Member binarySearch(int id) {
        // ترتيب الأعضاء بالـ ID أولاً لضمان عمل البحث الثنائي [cite: 18]
        quickSort(allMembers, 0, allMembers.size() - 1);
        
        int low = 0;
        int high = allMembers.size() - 1;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            int midId = allMembers.get(mid).id;
            
            if (midId == id) return allMembers.get(mid);
            if (midId < id) low = mid + 1;
            else high = mid - 1;
        }
        return null;
    }

    // 2. البحث عن العضو بالاسم (Linear Search)
    private Member linearSearchByName(String name) {
        for (Member m : allMembers) {
            if (m.name != null && m.name.equalsIgnoreCase(name)) return m;
        }
        return null;
    }

    // 3. البحث عن النادي بالاسم (Search for club by name) - مطلوب في Topic 4 [cite: 18]
    private Club searchClubByName(String name) {
    for (Club c : allClubs) {
        if (c.name.equalsIgnoreCase(name)) {
            return c;
        }
    }
    return null;
}
    private void refreshStaffData() {
        staffTableModel.setRowCount(0);
        swimModel.setRowCount(0); footModel.setRowCount(0); basketModel.setRowCount(0);
        clubsTableModel.setRowCount(0);
        for (Club c : allClubs) {
            clubsTableModel.addRow(new Object[]{
            c.name,
            c.manager,
            c.location,
            c.branches
    });
}
        for(Member m : allMembers) {
            staffTableModel.addRow(new Object[]{m.id, m.name, m.age, m.phone, m.children});
            if (m.registeredSports.stream().anyMatch(s -> s.name.equals("Swimming"))) swimModel.addRow(new Object[]{m.id, m.name, m.age});
            if (m.registeredSports.stream().anyMatch(s -> s.name.equals("Football"))) footModel.addRow(new Object[]{m.id, m.name, m.age});
            if (m.registeredSports.stream().anyMatch(s -> s.name.equals("Basketball"))) basketModel.addRow(new Object[]{m.id, m.name, m.age});
        }
    }

    private void refreshCustomerData() {
    sportsTableModel.setRowCount(0);

    for (Sport s : sportsList) {
        int count = 0;

        for (Member m : allMembers) {
            for (Sport s2 : m.registeredSports) {
                if (s2.name.equals(s.name)) {
                    count++;
                    break;
                }
            }
        }

        sportsTableModel.addRow(new Object[]{
                s.name,
                s.time,
                s.day,
               (s.numberOfTeams - count)
        });
    }
}

private JButton createStyledButton(String text, Color color) {
    JButton b = new JButton(text);
    b.setBackground(color);
    b.setForeground(Color.WHITE);
    b.setFont(new Font("Arial", Font.BOLD, 12));
    return b;
}


public static void main(String[] args) {
    new ClubSystem();
}
}
    

// كلاس لتمثيل أماكن النادي وإحداثياتها
class Node {
    String name;
    int x, y;
    Node(String name, int x, int y) { this.name = name; this.x = x; this.y = y; }
}

// لوحة الخريطة الذكية - Smart Map Visualization
class ClubMapPanel extends JPanel {
    List<Node> nodes = new ArrayList<>();
    int[][] adjMatrix = new int[6][6];
    List<Integer> shortestPath = new ArrayList<>();

    public ClubMapPanel() {
        setBackground(new Color(230, 245, 255)); // خلفية لبني
        initMap();
    }

    private void initMap() {
        // توزيع أماكن النادي على الشاشة بشكل شيك
        nodes.add(new Node("Main Gate", 50, 300));       // 0
        nodes.add(new Node("Swimming Pool", 250, 100));  // 1
        nodes.add(new Node("Football Field", 550, 150)); // 2
        nodes.add(new Node("Basketball Court", 550, 450));// 3
        nodes.add(new Node("Gym & Spa", 250, 500));      // 4
        nodes.add(new Node("Cafeteria", 300, 300));      // 5

        // إدخال المسافات (الوزن) بناءً على ملف Dijkstra
        addEdge(0, 1, 15); addEdge(0, 4, 25); addEdge(0, 5, 20);
        addEdge(1, 2, 20); addEdge(1, 5, 10);
        addEdge(2, 3, 10); addEdge(5, 3, 15);
        addEdge(4, 3, 12); addEdge(4, 5, 10);
    }

    private void addEdge(int u, int v, int w) { adjMatrix[u][v] = w; adjMatrix[v][u] = w; }

    public void calculateDijkstra(String startName, String endName) {
        int start = -1, end = -1;
        for(int i=0; i<nodes.size(); i++) {
            if(nodes.get(i).name.equals(startName)) start = i;
            if(nodes.get(i).name.equals(endName)) end = i;
        }
        if (start == -1 || end == -1) return;

        int n = nodes.size();
        int[] dist = new int[n];
        int[] prev = new int[n];
        boolean[] visited = new boolean[n];
        Arrays.fill(dist, Integer.MAX_VALUE);
        Arrays.fill(prev, -1);
        dist[start] = 0;

        for (int i = 0; i < n; i++) {
            int u = -1;
            for (int j = 0; j < n; j++) {
                if (!visited[j] && (u == -1 || dist[j] < dist[u])) u = j;
            }
            if (dist[u] == Integer.MAX_VALUE) break;
            visited[u] = true;
            for (int v = 0; v < n; v++) {
                if (adjMatrix[u][v] > 0 && dist[u] + adjMatrix[u][v] < dist[v]) {
                    dist[v] = dist[u] + adjMatrix[u][v];
                    prev[v] = u;
                }
            }
        }
        shortestPath.clear();
        for (int at = end; at != -1; at = prev[at]) shortestPath.add(at);
        Collections.reverse(shortestPath);
        repaint();
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        Graphics2D g2 = (Graphics2D) g;
        g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

        // رسم الروابط بين الأماكن
        g2.setStroke(new BasicStroke(2));
        g2.setColor(new Color(180, 180, 180));
        for (int i = 0; i < nodes.size(); i++) {
            for (int j = i + 1; j < nodes.size(); j++) {
                if (adjMatrix[i][j] > 0) {
                    g2.drawLine(nodes.get(i).x + 20, nodes.get(i).y + 20, nodes.get(j).x + 20, nodes.get(j).y + 20);
                }
            }
        }

        // تلوين المسار الأقصر باللون الأحمر "Dijkstra Path"
        if (shortestPath.size() > 1) {
            g2.setColor(Color.RED);
            g2.setStroke(new BasicStroke(5));
            for (int i = 0; i < shortestPath.size() - 1; i++) {
                Node n1 = nodes.get(shortestPath.get(i));
                Node n2 = nodes.get(shortestPath.get(i+1));
                g2.drawLine(n1.x + 20, n1.y + 20, n2.x + 20, n2.y + 20);
            }
        }

        // رسم الدوائر الملونة لكل جزء في النادي
        for (Node n : nodes) {
            g2.setColor(new Color(0, 102, 204)); 
            g2.fillOval(n.x, n.y, 45, 45);
            g2.setColor(Color.WHITE);
            g2.drawOval(n.x, n.y, 45, 45);
            g2.setColor(Color.BLACK);
            g2.setFont(new Font("Tahoma", Font.BOLD, 11));
            g2.drawString(n.name, n.x - 15, n.y - 10);
        }
    }
}
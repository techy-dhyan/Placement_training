import java.util.*;

/*3. Phone Contact Management

**Scenario:**
Create a basic contact management system.

Use:


Map<String, String> contacts = new HashMap<>();
Where:

* **Key** → Person's name
* **Value** → Phone number

Example:

```text
Arun     → 9876543210
Kumar    → 9123456780
Priya    → 9988776655
Divya    → 9000011111
```

**Requirements:**

1. Add a new contact.
2. Search for a contact by name.
3. Update a phone number.
4. Delete a contact.
5. Display all contacts.
6. Check whether a name exists.
7. Check whether a particular phone number exists.

**Example:**

```text
Search: Kumar

Output:
Kumar → 9123456780
```

If the contact doesn't exist:

```text
Contact not found
```

**Map concepts:** `put()`, `get()`, `remove()`, `containsKey()`, `containsValue()`, `entrySet()`.

*/
import java.util.*;

public class map_phone_number {
    static Map<String, Integer> map = new HashMap<>();

    static void add_contact(String name, int number) {
        map.put(name, number);
        System.out.println("Contact added");
    }

    static void search_contact(String name) {
        if (map.containsKey(name)) {
            System.out.println(name + ": " + map.get(name));
        } else {
            System.out.println("Contact not found");
        }
    }

    static void update_number(String name, int number) {
        if (map.containsKey(name)) {
            map.put(name, number);
            System.out.println("Contact updated");
        } else {
            System.out.println("Contact not found");
        }
    }

    static void delete_contact(String name) {
        if (map.containsKey(name)) {
            map.remove(name);
            System.out.println("Contact deleted");
        } else {
            System.out.println("Contact not found");
        }
    }

    static void display_contacts() {
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
        }
    }

    static void check_name(String name) {
        if (map.containsKey(name)) {
            System.out.println("Name exists");
        } else {
            System.out.println("Name does not exist");
        }
    }

    static void check_number(int number) {
        if (map.containsValue(number)) {
            System.out.println("Phone number exists");
        } else {
            System.out.println("Phone number does not exist");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. Add Contact");
            System.out.println("2. Search Contact");
            System.out.println("3. Update Number");
            System.out.println("4. Delete Contact");
            System.out.println("5. Display Contacts");
            System.out.println("6. Check Name");
            System.out.println("7. Check Phone Number");
            System.out.println("8. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();
            sc.nextLine();

            switch (choice) {
                case 1:
                    System.out.print("Enter name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter phone number: ");
                    int number = sc.nextInt();

                    add_contact(name, number);
                    break;

                case 2:
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    search_contact(name);
                    break;

                case 3:
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    System.out.print("Enter new phone number: ");
                    number = sc.nextInt();

                    update_number(name, number);
                    break;

                case 4:
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    delete_contact(name);
                    break;

                case 5:
                    display_contacts();
                    break;

                case 6:
                    System.out.print("Enter name: ");
                    name = sc.nextLine();

                    check_name(name);
                    break;

                case 7:
                    System.out.print("Enter phone number: ");
                    number = sc.nextInt();

                    check_number(number);
                    break;

                case 8:
                    return;

                default:
                    System.out.println("Invalid choice");
            }
        }
    }
}

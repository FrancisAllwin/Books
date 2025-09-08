1. **`Libraryitem` (Parent Class)**

   * **Attributes (Private):**

     * `title: String`
     * `author: String`
     * `year: int`
   * **Methods (Public):**

     * `getTitle(): String`
     * `getAuthor(): String`
     * `getYear(): int`
     * `displayInfo(): void`
   * This is the **base class**, common for all library items.

---

2. **`Book` (Child Class of Libraryitem)**

   * **Attribute:**

     * `genre: String`
   * **Method:**

     * `displayInfo(): void` (overrides parent’s method)
   * Specializes the parent by adding a **genre**.

---

3. **`Magazine` (Child Class of Libraryitem)**

   * **Attribute:**

     * `issueNumber: int`
   * **Method:**

     * `displayInfo(): void` (overrides parent’s method)
   * Specializes the parent by adding an **issue number**.

---

4. **`Library` (Manager/Container Class)**

   * **Attributes:**

     * `items: Libraryitem[]` (array of Libraryitem)
     * `count: int` (tracks number of items)
   * **Methods:**

     * `Library(size: int)` → constructor
     * `addItem(item: Libraryitem): void` → adds book/magazine
     * `showAllItems(): void` → prints details of all items
   * This is a **collection class** that holds multiple `Libraryitem` objects.

---

5. **`Books` (Main Class)**

   * **Method:**

     * `main(args: String[]): void` → Entry point of the program.
   * Runs the menu and lets users add/show books and magazines.

---

## 🔗 Relationships

* **Inheritance:**

  * `Book` → `Libraryitem`
  * `Magazine` → `Libraryitem`
* **Association:**

  * `Library` → has many `Libraryitem` objects (books + magazines).
* **Entry Point:**

  * `Books` uses `Library` to interact with the system.

---

SPLITWISE APP - CORRECTED & CONNECTED VERSION
================================================

FOLDER STRUCTURE
----------------
SplitwiseApp/
  java/
    Person.java          -> ek group member (naam validate karta hai, equals/hashCode)
    Expense.java          -> ek expense ki details (kisne pay kiya, kitna, kis din, kin logon mein split)
    Transaction.java      -> ek COMPLETED payment ka permanent record (from, to, amount, date)
  dsa/
    BalanceManager.java   -> HashMap se har person ka balance
    ExpenseManager.java   -> ArrayList se saari expenses ki history
    Payment.java           -> ek PENDING settlement payment (from -> to -> amount)
    PaymentQueue.java      -> Queue (FIFO) se pending payments
    SettlementManager.java -> debtors/creditors match karke minimum payments banata hai
    TransactionManager.java -> ArrayList se saari COMPLETE ho chuki payments ki history
  gui/
    Main.java              -> Swing GUI, upar ke sab classes se CONNECTED
    RoundedButton.java      -> modern rounded/hover button (GUI polish ke liye)

NOTE: Koi bhi file mein "package" statement nahi hai (bilkul aapke original
project jaisa) - sirf folders insaan ke parhne/samajhne ke liye organize kiye
gaye hain. Wajah: Java mein package ka naam "java" nahi rakha ja sakta (JDK
khud isay reserve karta hai), is liye sab classes ko simple/default rakha gaya
hai - is se code bhi asaan rehta hai.

KYA THEEK/NAYA KIYA GAYA HAI
------------------------------
1. GUI ab apni khud ki temporary ArrayLists use nahi karti - seedha BalanceManager,
   ExpenseManager, PaymentQueue aur SettlementManager ke objects use karti hai.
2. "Add Person" ab do steps mein hai: pehle "kitne log add karne hain" (number),
   phir sab names ek sath enter karke "Add All" se ek click mein sab add ho jate hain.
3. "Add Expense" mein "Split Among" ki multi-select list hai, taake pata chale
   expense kin logon mein divide honi hai.
4. Har Expense mein ab DATE bhi record hoti hai - "Bill History" page par
   har bill ke sath date dikhti hai.
5. "Balances", "Bill History" aur "Pending Payments" pages ab plain text ki
   jagah nice card-style rows mein dikhte hain (color-coded: green = receive,
   red = owe). Rows ki height fix ki gayi hai taake list stretch/shift ho kar
   ajeeb na dikhe (Swing ka BoxLayout stretching issue fix kiya gaya).
6. Buttons ab rounded corners aur hover effect ke sath modern dikhte hain
   (RoundedButton class).
7. Sidebar mein current page highlight hoti hai (active button ka color change).
8. Top-right "Z" profile avatar aur sidebar ka "DSA Based Project" footer text
   hata diya gaya hai - GUI ab zyada clean hai.
9. Settlement calculate karne par balance turant zero nahi hoti - jab tak aap
   "Complete Next Payment" na dabayein, balance owe/receive hi dikhati hai.
   Isi wajah se dobara "Calculate Settlement" dabane par purana plan clear ho
   kar naya sahi plan banta hai (duplicate nahi hota).
10. Teen saaf folders: java (Person, Expense, Transaction - model classes), dsa
    (data structure/manager classes), gui (interface) - jaisa aapne chaha tha.
11. "Add Person" ab Person class se naam validate karti hai (khali naam ya
    duplicate turant reject ho jata hai - equals/hashCode Person class mein hai).
12. Jab "Pending Payments" page mein koi payment "Complete" hoti hai, tab uska
    permanent Transaction record TransactionManager mein save hota hai - naya
    "Transaction History" page (sidebar mein) ye completed payments dikhata hai
    date ke sath. (Payment class = pending/planned, Transaction class = complete
    ho chuki, permanent record - dono ka alag kaam hai, duplicate nahi.)

COMPILE AUR RUN KARNE KA TAREEQA
----------------------------------
Terminal / Command Prompt mein SplitwiseApp folder ke andar jayein, phir:

    javac -d out java/*.java dsa/*.java gui/*.java
    java -cp out Main

(Windows par bhi yehi commands chalein ge, bas javac/java aapke system par
installed hone chahiye - JDK 8 ya us se upar.)

Agar IntelliJ / Eclipse / VS Code mein khol rahe hain to poore "SplitwiseApp"
folder ko project ke roop mein open karein aur Main.java (gui folder) ko
run karein - koi package setup ki zaroorat nahi.


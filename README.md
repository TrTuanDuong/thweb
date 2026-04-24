# House Search App (doc lap trong folder tt)

Ung dung nay duoc tao rieng trong thu muc `tt`, khong lien quan den code hien co cua du an goc.

## Yeu cau da dap ung

- CSDL 1 bang `houses` gom cac cot: `id (TEXT)`, `address (TEXT)`, `area (INT)`, `type (TEXT)`, `sold (INT)`.
- Co du lieu mau duoc khai bao trong `src/main/resources/schema.sql`.
- Trang dau vao (`index.jsp`) co 4 o nhap va nut `Search`.
- Server tim cac ban ghi khop it nhat 1 truong trong 4 truong `id/address/area/type`.
- Trang ket qua (`results.jsp`) hien thi dang bang va cot availability:
  - `Buy` neu `sold = 0`
  - `Sold` neu `sold = 1`
- Nhan `Buy` se cap nhat `sold = 1` trong CSDL va quay lai trang dau.
- Session luu gia tri 4 o tim kiem va hien thi lai khi quay ve trang dau.

## Cau truc chinh

- `src/main/resources/schema.sql`: tao bang va seed data cho PostgreSQL.
- `src/main/java/com/tt/houses/dao/DatabaseManager.java`: khoi tao ket noi PostgreSQL va chay schema.
- `src/main/java/com/tt/houses/dao/HouseDao.java`: tim kiem va mua nha.
- `src/main/java/com/tt/houses/servlet/SearchServlet.java`: xu ly Search.
- `src/main/java/com/tt/houses/servlet/BuyServlet.java`: xu ly Buy.
- `src/main/webapp/index.jsp`: giao dien tim kiem.
- `src/main/webapp/results.jsp`: giao dien ket qua.

## Chay local

1. Tao database PostgreSQL va seed du lieu nhanh bang script:

```bash
psql -U postgres -d postgres -f sql/postgresql-init.sql
```

2. Dat bien moi truong:

```bash
export DB_HOST=localhost
export DB_PORT=5432
export DB_NAME=house_search_db
export DB_USER=postgres
export DB_PASSWORD='mat_khau_cua_ban'
```

3. Build war:

```bash
mvn clean package
```

4. Deploy file `target/house-search-app.war` len servlet container (Tomcat 10+).

5. Mo trinh duyet:

```text
http://localhost:8080/house-search-app/
```

## Luu y

- App se connect toi PostgreSQL thong qua `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, `DB_PASSWORD`.
- `schema.sql` va `sql/postgresql-init.sql` deu tao bang va seed du lieu khi CSDL chua co ban ghi trung `id`.
# thweb

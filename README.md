# BT4 - CustomUserDetailsService va PasswordEncoder

## Phan 1 - Phan tich logic

### Vai tro cua `UserDetailsService`

- Day la thanh phan Spring Security goi ra khi can tim nguoi dung theo `username`.
- No doc du lieu nguoi dung tu nguon luu tru thuc te, thuong la database.
- Ket qua tra ve la `UserDetails`, chua username, password hash, roles, trang thai tai khoan.

### Vai tro cua `PasswordEncoder`

- Dung de ma hoa mat khau khi dang ky hoac tao tai khoan.
- Dung de doi chieu mat khau raw va password hash khi dang nhap.
- Tranh viec so sanh password dang plain text.

### Vi sao plain text hoac `NoOpPasswordEncoder` rat nguy hiem

- Lo database la lo toan bo mat khau that.
- Nguoi dung thuong tai su dung mat khau cho email, ngan hang, mang xa hoi.
- Nhan vien noi bo, log he thong, backup, dump database deu co the tro thanh diem ro ri.
- Khong co kha nang phong thu truoc tan cong rainbow table, brute force, credential stuffing.

### Vi sao `BCryptPasswordEncoder` duoc khuyen nghi

- Co salt tu dong cho moi password.
- La thuat toan cham co chu dich, tang chi phi brute force.
- Co strength factor de nang muc do kho theo thoi gian.
- Da duoc ho tro rong rai trong Spring Security va thuc te san xuat.

## Phan 2 - So do luong xac thuc

```mermaid
graph TD
    A[Client gui username/password] --> B[Spring Security Filter Chain]
    B --> C[AuthenticationManager]
    C --> D[DaoAuthenticationProvider]
    D --> E[CustomUserDetailsService.loadUserByUsername]
    E --> F[LibraryUserRepository truy van database]
    F --> E
    E --> D
    D --> G[PasswordEncoder.matches raw password voi password hash]
    G -->|Dung| H[Tra ve Authentication da xac thuc]
    G -->|Sai| I[BadCredentialsException]
    H --> J[SecurityContextHolder luu thong tin dang nhap]
    J --> K[Controller/Resource duoc phep truy cap]
```

## Thanh phan da duoc phac thao trong project

- `LibraryUser`: mo hinh nguoi dung va tap role
- `LibraryUserRepository`: hop dong truy van nguoi dung
- `InMemoryLibraryUserRepository`: gia lap database de minh hoa
- `CustomUserDetailsService`: chuyen du lieu user sang `UserDetails`
- `SecurityBeans`: khai bao `BCryptPasswordEncoder`

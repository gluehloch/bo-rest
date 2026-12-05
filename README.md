# Eclipse / Start configuration

Main-Class:
```bash
de.betoffice.web.boot.BetofficeBootApplication
```

VM Arguments:
```bash
-Dspring.profiles.active=dev
```

GreenMail Standalone Variante starten:
```bash
java "-Dgreenmail.setup.test.all" "-Dgreenmail.users=betoffice:betoffice@bar.com" -jar .\greenmail-standalone-2.1.15.jar
```
Die Anwendung kann unter `http://127.0.0.1:8080/` aufgerufen werden.

z.B.
```bash
curl -X 'GET' \
  'http://127.0.0.1:8080/api/user/andre.winkler%40web.de/messages/inbox' \
  -H 'accept: application/json'
```

Output
```json
[
  {
    "uid": "1",
    "Message-ID": "<431403692.1.1795369895250@host.docker.internal>",
    "subject": "Mail Adresse wurde geändert",
    "contentType": "text/plain; charset=UTF-8",
    "mimeMessage": "Return-Path: <betoffice@andre-winkler.de>\r\nReceived: from 127.0.0.1 (HELO host.docker.internal); Sun Nov 22 18:51:35 CET 2026\r\nDate: Sun, 22 Nov 2026 18:51:35 +0100 (CET)\r\nFrom: betoffice@andre-winkler.de\r\nTo: andre.winkler@web.de\r\nMessage-ID: <431403692.1.1795369895250@host.docker.internal>\r\nSubject: =?UTF-8?Q?Mail_Adresse_wurde_ge=C3=A4ndert?=\r\nMIME-Version: 1.0\r\nContent-Type: text/plain; charset=UTF-8\r\nContent-Transfer-Encoding: quoted-printable\r\n\r\nHallo Frosch! Du m=C3=B6chtest deine Mail Adresse =C3=A4ndern? Dann bitte b=\r\nest=C3=A4tige deine neue Mail-Adresse =C3=BCber den folgenden Link: http://=\r\nlocalhost:8080/betoffice/confirm/7e345a19-1d7f-4c2e-bfd3-7b522904886e"
  }
]
```

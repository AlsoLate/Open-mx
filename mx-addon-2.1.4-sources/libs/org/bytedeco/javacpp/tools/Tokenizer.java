package org.bytedeco.javacpp.tools;

import java.io.BufferedReader;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.util.ArrayList;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/Tokenizer.class */
class Tokenizer implements Closeable {
    File file;
    String text;
    Reader reader;
    String lineSeparator;
    int lastChar;
    int lineNumber;
    StringBuilder buffer;

    Tokenizer(Reader reader, File file, int lineNumber) {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.reader = reader;
        this.file = file;
        this.lineNumber = lineNumber;
    }

    Tokenizer(String text, File file, int lineNumber) {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.text = text;
        this.reader = new StringReader(text);
        this.file = file;
        this.lineNumber = lineNumber;
    }

    Tokenizer(File file) throws IOException {
        this(file, null);
    }

    Tokenizer(File file, String encoding) throws IOException {
        this.file = null;
        this.text = null;
        this.reader = null;
        this.lineSeparator = null;
        this.lastChar = -1;
        this.lineNumber = 1;
        this.buffer = new StringBuilder();
        this.file = file;
        FileInputStream fis = new FileInputStream(file);
        this.reader = new BufferedReader(encoding != null ? new InputStreamReader(fis, encoding) : new InputStreamReader(fis));
        this.reader.mark(1);
        if (this.reader.read() != 65279) {
            this.reader.reset();
        }
    }

    public void filterLines(String[] patterns, boolean skip) throws IOException {
        String line;
        if (patterns == null) {
            return;
        }
        StringBuilder lines = new StringBuilder();
        BufferedReader lineReader = this.reader instanceof BufferedReader ? (BufferedReader) this.reader : new BufferedReader(this.reader);
        while (true) {
            String line2 = lineReader.readLine();
            if (line2 != null) {
                int i = 0;
                while (i < patterns.length && !line2.matches(patterns[i])) {
                    i += 2;
                }
                if (i < patterns.length) {
                    if (!skip) {
                        lines.append(line2 + "\n");
                    }
                    while (i + 1 < patterns.length && (line = lineReader.readLine()) != null) {
                        if (!skip) {
                            lines.append(line + "\n");
                        }
                        if (line.matches(patterns[i + 1])) {
                            break;
                        }
                    }
                } else if (skip) {
                    lines.append(line2 + "\n");
                }
            } else {
                this.reader.close();
                this.reader = new StringReader(lines.toString());
                return;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.reader.close();
    }

    int readChar() throws IOException {
        String str;
        if (this.lastChar != -1) {
            int c = this.lastChar;
            this.lastChar = -1;
            return c;
        }
        int c2 = this.reader.read();
        if (c2 == 13 || c2 == 10) {
            if (this.text == null) {
                this.lineNumber++;
            }
            int c3 = c2 == 13 ? this.reader.read() : -1;
            if (this.lineSeparator == null) {
                if (c2 == 13 && c3 == 10) {
                    str = "\r\n";
                } else {
                    str = c2 == 13 ? "\r" : "\n";
                }
                this.lineSeparator = str;
            }
            if (c3 != 10) {
                this.lastChar = c3;
            }
            c2 = 10;
        }
        return c2;
    }

    public Token nextToken() throws IOException {
        int c;
        int c2;
        int c3;
        Token token = new Token();
        int c4 = readChar();
        this.buffer.setLength(0);
        if (Character.isWhitespace(c4)) {
            this.buffer.append((char) c4);
            while (true) {
                int i = readChar();
                c4 = i;
                if (i == -1 || !Character.isWhitespace(c4)) {
                    break;
                }
                this.buffer.append((char) c4);
            }
        }
        token.file = this.file;
        token.text = this.text;
        token.lineNumber = this.lineNumber;
        token.spacing = this.buffer.toString();
        this.buffer.setLength(0);
        if (Character.isLetter(c4) || c4 == 95) {
            token.type = 5;
            this.buffer.append((char) c4);
            while (true) {
                c = readChar();
                if (c == -1 || !(Character.isDigit(c) || Character.isLetter(c) || c == 95)) {
                    break;
                }
                this.buffer.append((char) c);
            }
            token.value = this.buffer.toString();
            this.lastChar = c;
        } else if (Character.isDigit(c4) || c4 == 46 || c4 == 45 || c4 == 43) {
            if (c4 == 46) {
                int c5 = readChar();
                if (c5 == 46) {
                    int c6 = readChar();
                    if (c6 == 46) {
                        token.type = 6;
                        token.value = "...";
                        return token;
                    }
                    this.lastChar = c6;
                } else {
                    this.lastChar = c5;
                }
            } else if (c4 == 45) {
                int c7 = readChar();
                if (c7 == 62) {
                    token.type = 6;
                    token.value = "->";
                    return token;
                }
                this.lastChar = c7;
            }
            token.type = c4 == 46 ? 2 : 1;
            this.buffer.append((char) c4);
            int prevc = 0;
            boolean exp = false;
            boolean large = false;
            boolean unsigned = false;
            boolean hex = false;
            boolean small = false;
            while (true) {
                c2 = readChar();
                if (c2 != -1 && (Character.isDigit(c2) || c2 == 46 || c2 == 45 || c2 == 43 || ((c2 >= 97 && c2 <= 102) || c2 == 105 || c2 == 108 || c2 == 117 || c2 == 120 || ((c2 >= 65 && c2 <= 70) || c2 == 73 || c2 == 76 || c2 == 85 || c2 == 88)))) {
                    switch (c2) {
                        case 46:
                            token.type = 2;
                            break;
                        case 69:
                        case 101:
                            exp = true;
                            break;
                        case 76:
                        case 108:
                            large = true;
                            break;
                        case 85:
                        case 117:
                            unsigned = true;
                            break;
                        case 88:
                        case 120:
                            hex = true;
                            break;
                    }
                    if (c2 != 108 && c2 != 76 && c2 != 117 && c2 != 85) {
                        this.buffer.append((char) c2);
                    }
                    prevc = c2;
                }
            }
            if (!hex && (exp || prevc == 102 || prevc == 70)) {
                token.type = 2;
            }
            if (token.type == 1 && !large) {
                try {
                    long high = Long.decode(this.buffer.toString()).longValue() >> 16;
                    small = high == 0 || high == -1;
                    long high2 = high >> 16;
                    large = (high2 == 0 || high2 == -1) ? false : true;
                } catch (NumberFormatException e) {
                    if (this.buffer.length() >= 16) {
                        large = true;
                    }
                }
            }
            if (this.buffer.toString().endsWith("i64")) {
                this.buffer.setLength(this.buffer.length() - 3);
                large = true;
            }
            if (token.type == 1 && (large || (unsigned && !hex && !small))) {
                this.buffer.append('L');
            }
            token.value = this.buffer.toString();
            this.lastChar = c2;
        } else if (c4 == 39) {
            token.type = 1;
            int c8 = readChar();
            boolean quote = true;
            if (c8 == 92) {
                c8 = readChar();
                if (c8 == 120) {
                    quote = false;
                    this.buffer.append('0');
                } else {
                    this.buffer.append('\'');
                    this.buffer.append('\\');
                }
            } else {
                this.buffer.append('\'');
            }
            this.buffer.append((char) c8);
            while (true) {
                int c9 = readChar();
                if (c9 == -1 || c9 == 39) {
                    break;
                }
                this.buffer.append((char) c9);
                if (c9 == 92) {
                    this.buffer.append((char) readChar());
                }
            }
            if (quote) {
                this.buffer.append('\'');
            }
            token.value = this.buffer.toString();
        } else if (c4 == 34) {
            token.type = 3;
            this.buffer.append('\"');
            while (true) {
                int c10 = readChar();
                if (c10 == -1 || c10 == 34) {
                    break;
                }
                this.buffer.append((char) c10);
                if (c10 == 92) {
                    this.buffer.append((char) readChar());
                }
            }
            this.buffer.append('\"');
            token.value = this.buffer.toString();
        } else if (c4 == 47) {
            int c11 = readChar();
            if (c11 == 47) {
                token.type = 4;
                this.buffer.append('/').append('/');
                int i2 = 0;
                while (true) {
                    int prevc2 = i2;
                    c3 = readChar();
                    if (c3 == -1 || (prevc2 != 92 && c3 == 10)) {
                        break;
                    }
                    this.buffer.append((char) c3);
                    i2 = c3;
                }
                token.value = this.buffer.toString();
                this.lastChar = c3;
            } else if (c11 == 42) {
                token.type = 4;
                this.buffer.append('/').append('*');
                int i3 = 0;
                while (true) {
                    int prevc3 = i3;
                    int c12 = readChar();
                    if (c12 == -1 || (prevc3 == 42 && c12 == 47)) {
                        break;
                    }
                    this.buffer.append((char) c12);
                    i3 = c12;
                }
                this.buffer.append('/');
                token.value = this.buffer.toString();
            } else {
                this.lastChar = c11;
                token.type = 47;
            }
        } else if (c4 == 58) {
            int c13 = readChar();
            if (c13 == 58) {
                token.type = 6;
                token.value = "::";
            } else {
                token.type = c4;
                this.lastChar = c13;
            }
        } else if (c4 == 38) {
            int c14 = readChar();
            if (c14 == 38) {
                token.type = 6;
                token.value = "&&";
            } else {
                token.type = c4;
                this.lastChar = c14;
            }
        } else if (c4 == 35) {
            int c15 = readChar();
            if (c15 == 35) {
                token.type = 6;
                token.value = "##";
            } else {
                token.type = c4;
                this.lastChar = c15;
            }
        } else if (c4 == 91) {
            int c16 = readChar();
            if (c16 == 91) {
                token.type = 6;
                token.value = "[[";
            } else {
                token.type = c4;
                this.lastChar = c16;
            }
        } else if (c4 == 93) {
            int c17 = readChar();
            if (c17 == 93) {
                token.type = 6;
                token.value = "]]";
            } else {
                token.type = c4;
                this.lastChar = c17;
            }
        } else if (c4 == 60) {
            int c18 = readChar();
            if (c18 == 61) {
                token.type = 6;
                token.value = "<=";
            } else {
                token.type = c4;
                this.lastChar = c18;
            }
        } else if (c4 == 62) {
            int c19 = readChar();
            if (c19 == 61) {
                token.type = 6;
                token.value = ">=";
            } else {
                token.type = c4;
                this.lastChar = c19;
            }
        } else {
            if (c4 == 92) {
                int c20 = readChar();
                if (c20 == 10) {
                    token.type = 4;
                    token.value = "\n";
                    return token;
                }
                this.lastChar = c20;
            }
            token.type = c4;
        }
        return token;
    }

    Token[] tokenize() {
        ArrayList<Token> tokens = new ArrayList<>();
        while (true) {
            try {
                Token token = nextToken();
                if (!token.isEmpty()) {
                    tokens.add(token);
                } else {
                    return (Token[]) tokens.toArray(new Token[tokens.size()]);
                }
            } catch (IOException ex) {
                throw new RuntimeException(ex);
            }
        }
    }
}

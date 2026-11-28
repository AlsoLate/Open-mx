package org.bytedeco.javacpp.tools;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import okhttp3.HttpUrl;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacpp-1.5.12.jar:org/bytedeco/javacpp/tools/TokenIndexer.class */
class TokenIndexer {
    InfoMap infoMap;
    Token[] array;
    final boolean isCFile;
    boolean raw = false;
    int index = 0;
    int counter = 0;

    TokenIndexer(InfoMap infoMap, Token[] array, boolean isCFile) {
        this.infoMap = null;
        this.array = null;
        this.infoMap = infoMap;
        this.array = array;
        this.isCFile = isCFile;
    }

    Token[] filter(Token[] array, int index) {
        if (index + 1 < array.length && array[index].match('#') && array[index + 1].match(Token.IF, Token.IFDEF, Token.IFNDEF)) {
            List<Token> tokens = new ArrayList<>();
            for (int i = 0; i < index; i++) {
                tokens.add(array[i]);
            }
            int count = 0;
            Info info = null;
            boolean define = true;
            boolean z = false;
            while (true) {
                boolean defined = z;
                if (index >= array.length) {
                    break;
                }
                String spacing = array[index].spacing;
                int n = spacing.lastIndexOf(10) + 1;
                Token keyword = null;
                if (array[index].match('#')) {
                    if (array[index + 1].match(Token.IF, Token.IFDEF, Token.IFNDEF)) {
                        count++;
                    }
                    if (count == 1 && array[index + 1].match(Token.IF, Token.IFDEF, Token.IFNDEF, Token.ELIF, Token.ELSE, Token.ENDIF)) {
                        keyword = array[index + 1];
                    }
                    if (array[index + 1].match(Token.ENDIF)) {
                        count--;
                    }
                }
                if (keyword != null) {
                    index += 2;
                    Token comment = new Token();
                    comment.type = 4;
                    comment.spacing = spacing.substring(0, n);
                    comment.value = "// " + spacing.substring(n) + "#" + keyword.spacing + keyword;
                    tokens.add(comment);
                    String value = HttpUrl.FRAGMENT_ENCODE_SET;
                    while (index < array.length && array[index].spacing.indexOf(10) < 0) {
                        if (!array[index].match(4)) {
                            value = value + array[index].spacing + array[index];
                        }
                        comment.value += (array[index].match("\n") ? "\n// " : array[index].spacing + array[index].toString().replaceAll("\n", "\n// "));
                        index++;
                    }
                    if (keyword.match(Token.IF, Token.IFDEF, Token.IFNDEF, Token.ELIF)) {
                        define = info == null || !defined;
                        info = this.infoMap.getFirst(value);
                        if (info != null) {
                            define = keyword.match(Token.IFNDEF) ? !info.define : info.define;
                        } else {
                            try {
                                define = Integer.decode(value.trim()).intValue() != 0;
                            } catch (NumberFormatException e) {
                            }
                        }
                    } else if (keyword.match(Token.ELSE)) {
                        define = info == null || !define;
                    } else if (keyword.match(Token.ENDIF) && count == 0) {
                        break;
                    }
                } else if (define) {
                    int i2 = index;
                    index++;
                    tokens.add(array[i2]);
                } else {
                    index++;
                }
                z = define || defined;
            }
            while (index < array.length) {
                tokens.add(array[index]);
                index++;
            }
            array = (Token[]) tokens.toArray(new Token[tokens.size()]);
        }
        return array;
    }

    Token[] expand(Token[] array, int index, HashSet<String> alreadyExpanded) {
        if (index < array.length && this.infoMap.containsKey(array[index].value) && !alreadyExpanded.contains(array[index].value)) {
            alreadyExpanded.add(array[index].value);
            List<Info> infoList = this.infoMap.get(array[index].value);
            Info info = null;
            for (Info i : infoList) {
                if (i != null && i.cppText != null) {
                    info = i;
                }
            }
            if (info != null && info.cppText != null) {
                try {
                    Tokenizer tokenizer = new Tokenizer(info.cppText, array[index].file, array[index].lineNumber);
                    if (!tokenizer.nextToken().match('#') || !tokenizer.nextToken().match(Token.DEFINE) || !tokenizer.nextToken().match(info.cppNames[0])) {
                        return array;
                    }
                    List<Token> tokens = new ArrayList<>();
                    for (int i2 = 0; i2 < index; i2++) {
                        tokens.add(array[i2]);
                    }
                    List<String> params = new ArrayList<>();
                    List<Token>[] args = null;
                    Token token = tokenizer.nextToken();
                    if (info.cppNames[0].equals("__COUNTER__")) {
                        int i3 = this.counter;
                        this.counter = i3 + 1;
                        token.value = Integer.toString(i3);
                    }
                    String name = array[index].value;
                    boolean varargs = false;
                    if (token.match('(')) {
                        token = tokenizer.nextToken();
                        while (!token.isEmpty()) {
                            if (token.match(5)) {
                                params.add(token.value);
                            } else if (token.match("...")) {
                                params.add("__VA_ARGS__");
                                varargs = true;
                            } else if (token.match(')')) {
                                token = tokenizer.nextToken();
                                break;
                            }
                            token = tokenizer.nextToken();
                        }
                        int index2 = index + 1;
                        if (params.size() > 0 && (index2 >= array.length || !array[index2].match('('))) {
                            return array;
                        }
                        name = name + array[index2].spacing + array[index2];
                        args = new List[params.size()];
                        int count = 0;
                        int count2 = 0;
                        index = index2 + 1;
                        while (index < array.length) {
                            Token token2 = array[index];
                            name = name + token2.spacing + token2;
                            if (count2 == 0 && token2.match(')')) {
                                break;
                            }
                            if (count2 == 0 && token2.match(',') && (!varargs || count + 1 < args.length)) {
                                count++;
                            } else {
                                if (token2.match('(', '[', '{')) {
                                    count2++;
                                } else if (token2.match(')', ']', '}')) {
                                    count2--;
                                } else if (token2.match("]]")) {
                                    count2 -= 2;
                                }
                                if (count < args.length) {
                                    if (args[count] == null) {
                                        args[count] = new ArrayList<>();
                                    }
                                    args[count].add(token2);
                                }
                            }
                            index++;
                        }
                        for (int i4 = 0; i4 < args.length; i4++) {
                            if (args[i4] == null) {
                                args[i4] = Arrays.asList(new Token[0]);
                            } else if (this.infoMap.containsKey(args[i4].get(0).value)) {
                                args[i4] = Arrays.asList(expand((Token[]) args[i4].toArray(new Token[args[i4].size()]), 0, alreadyExpanded));
                            }
                        }
                    }
                    int startToken = tokens.size();
                    Info info2 = this.infoMap.getFirst(name);
                    while (true) {
                        if ((info2 != null && info2.skip) || token.isEmpty()) {
                            break;
                        }
                        boolean foundArg = false;
                        for (int i5 = 0; i5 < params.size(); i5++) {
                            if (params.get(i5).equals(token.value)) {
                                String s = token.spacing;
                                for (Token arg : args[i5]) {
                                    Token t = new Token(arg);
                                    if (s != null) {
                                        t.spacing += s;
                                    }
                                    tokens.add(t);
                                    s = null;
                                }
                                foundArg = true;
                                break;
                            }
                        }
                        if (!foundArg) {
                            if (token.type == -1) {
                                token.type = 4;
                            }
                            tokens.add(token);
                        }
                        token = tokenizer.nextToken();
                    }
                    int i6 = startToken;
                    while (i6 < tokens.size()) {
                        if (tokens.get(i6).match("##")) {
                            if (i6 > 0 && i6 + 1 < tokens.size() && !tokens.get(i6 - 1).match(',')) {
                                StringBuilder sb = new StringBuilder();
                                Token token3 = tokens.get(i6 - 1);
                                token3.value = sb.append(token3.value).append(tokens.get(i6 + 1).value).toString();
                                tokens.remove(i6);
                                tokens.remove(i6);
                                i6--;
                            } else {
                                tokens.remove(i6);
                            }
                        }
                        i6++;
                    }
                    for (int index3 = index + 1; index3 < array.length; index3++) {
                        tokens.add(array[index3]);
                    }
                    if ((info2 == null || !info2.skip) && startToken < tokens.size()) {
                        tokens.get(startToken).spacing = array[index].spacing;
                    }
                    array = (Token[]) tokens.toArray(new Token[tokens.size()]);
                } catch (IOException ex) {
                    throw new RuntimeException(ex);
                }
            }
        }
        return array;
    }

    int preprocess(int index, int count) {
        while (index < this.array.length) {
            Token[] a2 = null;
            HashSet<String> alreadyExpanded = new HashSet<>();
            while (a2 != this.array) {
                a2 = this.array;
                this.array = filter(this.array, index);
                this.array = expand(this.array, index, alreadyExpanded);
            }
            if (!this.array[index].match(4)) {
                count--;
                if (count < 0) {
                    break;
                }
            }
            index++;
        }
        Token[] a3 = null;
        HashSet<String> alreadyExpanded2 = new HashSet<>();
        while (a3 != this.array) {
            a3 = this.array;
            this.array = filter(this.array, index);
            this.array = expand(this.array, index, alreadyExpanded2);
        }
        return index;
    }

    Token get() {
        return get(0);
    }

    Token get(int i) {
        int k = this.raw ? this.index + i : preprocess(this.index, i);
        if (k < this.array.length) {
            return this.array[k];
        }
        return this.array[this.array.length - 1].match(Token.EOF) ? this.array[this.array.length - 1] : Token.EOF;
    }

    Token next() {
        this.index = this.raw ? this.index + 1 : preprocess(this.index, 1);
        if (this.index < this.array.length) {
            return this.array[this.index];
        }
        return this.array[this.array.length - 1].match(Token.EOF) ? this.array[this.array.length - 1] : Token.EOF;
    }
}

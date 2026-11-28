package org.bytedeco.javacv;

import okhttp3.HttpUrl;
import org.bytedeco.opencv.opencv_core.CvMat;
import org.bytedeco.opencv.opencv_core.IplImage;

/* JADX INFO: loaded from: mx-addon-2.1.4crk.jar:META-INF/jars/javacv-1.5.12.jar:org/bytedeco/javacv/Blobs.class */
public class Blobs {
    public static int MaxLabel;
    public int LabelA;
    public int LabelB;
    public int LabelC;
    public int LabelD;
    public int ColorA;
    public int ColorB;
    public int ColorC;
    public int ColorD;
    public int jrow;
    public int jcol;
    static double iField;
    static double jField;
    static double[] iProperty;
    static double[] jProperty;
    static int BLOBROWCOUNT = 3500;
    static int BLOBCOLCOUNT = 2700;
    static int BLOBTOTALCOUNT = (BLOBROWCOUNT + BLOBCOLCOUNT) * 5;
    public static int BLOBLABEL = 0;
    public static int BLOBPARENT = 1;
    public static int BLOBCOLOR = 2;
    public static int BLOBAREA = 3;
    public static int BLOBPERIMETER = 4;
    public static int BLOBSUMX = 5;
    public static int BLOBSUMY = 6;
    public static int BLOBSUMXX = 7;
    public static int BLOBSUMYY = 8;
    public static int BLOBSUMXY = 9;
    public static int BLOBMINX = 10;
    public static int BLOBMAXX = 11;
    public static int BLOBMINY = 12;
    public static int BLOBMAXY = 13;
    public static int BLOBDATACOUNT = 14;
    public static int[][] LabelMat = new int[BLOBROWCOUNT][BLOBCOLCOUNT];
    public static double[][] RegionData = new double[BLOBTOTALCOUNT][BLOBDATACOUNT];
    public static int[] SubsumedLabel = new int[BLOBTOTALCOUNT];
    public static int[] CondensationMap = new int[BLOBTOTALCOUNT];

    public void PrintRegionData() {
        PrintRegionData(0, MaxLabel);
    }

    public void PrintRegionData(int Label0, int Label1) {
        if (Label0 < 0) {
            Label0 = 0;
        }
        if (Label1 > MaxLabel) {
            Label1 = MaxLabel;
        }
        if (Label1 < Label0) {
            return;
        }
        for (int Label = Label0; Label <= Label1; Label++) {
            double[] Property = RegionData[Label];
            int ThisLabel = (int) Property[BLOBLABEL];
            int ThisParent = (int) Property[BLOBPARENT];
            int ThisColor = (int) Property[BLOBCOLOR];
            double ThisArea = Property[BLOBAREA];
            double ThisPerimeter = Property[BLOBPERIMETER];
            double ThisSumX = Property[BLOBSUMX];
            double ThisSumY = Property[BLOBSUMY];
            double ThisSumXX = Property[BLOBSUMXX];
            double ThisSumYY = Property[BLOBSUMYY];
            double ThisSumXY = Property[BLOBSUMXY];
            int ThisMinX = (int) Property[BLOBMINX];
            int ThisMaxX = (int) Property[BLOBMAXX];
            int ThisMinY = (int) Property[BLOBMINY];
            int ThisMaxY = (int) Property[BLOBMAXY];
            String Str1 = " " + Label + ": L[" + ThisLabel + "] P[" + ThisParent + "] C[" + ThisColor + "]";
            String Str2 = " AP[" + ThisArea + ", " + ThisPerimeter + "]";
            String Str3 = " M1[" + ThisSumX + ", " + ThisSumY + "] M2[" + ThisSumXX + ", " + ThisSumYY + ", " + ThisSumXY + "]";
            String Str4 = " MINMAX[" + ThisMinX + ", " + ThisMaxX + ", " + ThisMinY + ", " + ThisMaxY + "]";
            String Str = Str1 + Str2 + Str3 + Str4;
            System.out.println(Str);
        }
        System.out.println();
    }

    public static int NextRegion(int Parent, int Color, double MinArea, double MaxArea, int Label) {
        double DParent = Parent;
        double DColor = Color;
        if (DColor > 0.0d) {
            DColor = 1.0d;
        }
        int i = Label;
        while (i <= MaxLabel) {
            double[] Region = RegionData[i];
            double ThisParent = Region[BLOBPARENT];
            double ThisColor = Region[BLOBCOLOR];
            if ((DParent < 0.0d || DParent == ThisParent) && ((DColor < 0.0d || DColor == ThisColor) && Region[BLOBAREA] >= MinArea && Region[BLOBAREA] <= MaxArea)) {
                break;
            }
            i++;
        }
        if (i > MaxLabel) {
            i = -1;
        }
        return i;
    }

    public static int PriorRegion(int Parent, int Color, double MinArea, double MaxArea, int Label) {
        double DParent = Parent;
        double DColor = Color;
        if (DColor > 0.0d) {
            DColor = 1.0d;
        }
        int i = Label;
        while (i >= 0) {
            double[] Region = RegionData[i];
            double ThisParent = Region[BLOBPARENT];
            double ThisColor = Region[BLOBCOLOR];
            if ((DParent < 0.0d || DParent == ThisParent) && ((DColor < 0.0d || DColor == ThisColor) && Region[BLOBAREA] >= MinArea && Region[BLOBAREA] <= MaxArea)) {
                break;
            }
            i--;
        }
        if (i < 0) {
            i = -1;
        }
        return i;
    }

    public void ResetRegion(int Label) {
        double[] RegionD = RegionData[Label];
        int i = BLOBLABEL;
        int i2 = BLOBPARENT;
        int i3 = BLOBCOLOR;
        int i4 = BLOBAREA;
        int i5 = BLOBPERIMETER;
        int i6 = BLOBSUMX;
        int i7 = BLOBSUMY;
        int i8 = BLOBSUMXX;
        int i9 = BLOBSUMYY;
        int i10 = BLOBSUMXY;
        int i11 = BLOBMINX;
        int i12 = BLOBMAXX;
        int i13 = BLOBMINY;
        RegionD[BLOBMAXY] = 0.0d;
        RegionD[i13] = 0.0d;
        RegionD[i12] = 0.0d;
        RegionD[i11] = 0.0d;
        RegionD[i10] = 0.0d;
        RegionD[i9] = 0.0d;
        RegionD[i8] = 0.0d;
        RegionD[i7] = 0.0d;
        RegionD[i6] = 0.0d;
        RegionD[i5] = 0.0d;
        RegionD[i4] = 0.0d;
        RegionD[i3] = 0.0d;
        RegionD[i2] = 0.0d;
        RegionD[i] = 0.0d;
        System.arraycopy(RegionD, 0, RegionData[Label], 0, BLOBDATACOUNT);
    }

    public void OldRegion(int NewLabelD, int Label1, int Label2) {
        int DeltaPerimeter = 0;
        if (Label1 >= 0 && Label1 != NewLabelD) {
            DeltaPerimeter = 0 + 1;
            double[] Region1 = RegionData[Label1];
            int i = BLOBPERIMETER;
            Region1[i] = Region1[i] + 1.0d;
            System.arraycopy(Region1, 0, RegionData[Label1], 0, BLOBDATACOUNT);
        }
        if (Label2 >= 0 && Label2 != NewLabelD) {
            DeltaPerimeter++;
            double[] Region2 = RegionData[Label2];
            int i2 = BLOBPERIMETER;
            Region2[i2] = Region2[i2] + 1.0d;
            System.arraycopy(Region2, 0, RegionData[Label2], 0, BLOBDATACOUNT);
        }
        this.LabelD = NewLabelD;
        double[] RegionD = RegionData[this.LabelD];
        RegionD[BLOBLABEL] = this.LabelD;
        int i3 = BLOBPARENT;
        RegionD[i3] = RegionD[i3] + 0.0d;
        int i4 = BLOBCOLOR;
        RegionD[i4] = RegionD[i4] + 0.0d;
        int i5 = BLOBAREA;
        RegionD[i5] = RegionD[i5] + 1.0d;
        int i6 = BLOBPERIMETER;
        RegionD[i6] = RegionD[i6] + ((double) DeltaPerimeter);
        int i7 = BLOBSUMX;
        RegionD[i7] = RegionD[i7] + ((double) this.jcol);
        int i8 = BLOBSUMY;
        RegionD[i8] = RegionD[i8] + ((double) this.jrow);
        int i9 = BLOBSUMXX;
        RegionD[i9] = RegionD[i9] + ((double) (this.jcol * this.jcol));
        int i10 = BLOBSUMYY;
        RegionD[i10] = RegionD[i10] + ((double) (this.jrow * this.jrow));
        int i11 = BLOBSUMXY;
        RegionD[i11] = RegionD[i11] + ((double) (this.jcol * this.jrow));
        RegionD[BLOBMINX] = Math.min(RegionD[BLOBMINX], this.jcol);
        RegionD[BLOBMAXX] = Math.max(RegionD[BLOBMAXX], this.jcol);
        RegionD[BLOBMINY] = Math.min(RegionD[BLOBMINY], this.jrow);
        RegionD[BLOBMAXY] = Math.max(RegionD[BLOBMAXY], this.jrow);
        System.arraycopy(RegionD, 0, RegionData[this.LabelD], 0, BLOBDATACOUNT);
    }

    public void NewRegion(int ParentLabel) {
        int i = MaxLabel + 1;
        MaxLabel = i;
        this.LabelD = i;
        double[] RegionD = RegionData[this.LabelD];
        RegionD[BLOBLABEL] = this.LabelD;
        RegionD[BLOBPARENT] = ParentLabel;
        RegionD[BLOBCOLOR] = this.ColorD;
        RegionD[BLOBAREA] = 1.0d;
        RegionD[BLOBPERIMETER] = 2.0d;
        RegionD[BLOBSUMX] = this.jcol;
        RegionD[BLOBSUMY] = this.jrow;
        RegionD[BLOBSUMXX] = this.jcol * this.jcol;
        RegionD[BLOBSUMYY] = this.jrow * this.jrow;
        RegionD[BLOBSUMXY] = this.jcol * this.jrow;
        RegionD[BLOBMINX] = this.jcol;
        RegionD[BLOBMAXX] = this.jcol;
        RegionD[BLOBMINY] = this.jrow;
        RegionD[BLOBMAXY] = this.jrow;
        System.arraycopy(RegionD, 0, RegionData[this.LabelD], 0, BLOBDATACOUNT);
        SubsumedLabel[this.LabelD] = -1;
        double[] RegionB = RegionData[this.LabelB];
        int i2 = BLOBPERIMETER;
        RegionB[i2] = RegionB[i2] + 1.0d;
        System.arraycopy(RegionB, 0, RegionData[this.LabelB], 0, BLOBDATACOUNT);
        double[] RegionC = RegionData[this.LabelC];
        int i3 = BLOBPERIMETER;
        RegionC[i3] = RegionC[i3] + 1.0d;
        System.arraycopy(RegionC, 0, RegionData[this.LabelC], 0, BLOBDATACOUNT);
    }

    public void Subsume(int GoodLabel, int BadLabel, int PSign) {
        this.LabelD = GoodLabel;
        double[] GoodRegion = RegionData[GoodLabel];
        double[] BadRegion = RegionData[BadLabel];
        GoodRegion[BLOBLABEL] = GoodRegion[BLOBLABEL];
        GoodRegion[BLOBPARENT] = GoodRegion[BLOBPARENT];
        GoodRegion[BLOBCOLOR] = GoodRegion[BLOBCOLOR];
        int i = BLOBAREA;
        GoodRegion[i] = GoodRegion[i] + BadRegion[BLOBAREA];
        int i2 = BLOBPERIMETER;
        GoodRegion[i2] = GoodRegion[i2] + (BadRegion[BLOBPERIMETER] * ((double) PSign));
        int i3 = BLOBSUMX;
        GoodRegion[i3] = GoodRegion[i3] + BadRegion[BLOBSUMX];
        int i4 = BLOBSUMY;
        GoodRegion[i4] = GoodRegion[i4] + BadRegion[BLOBSUMY];
        int i5 = BLOBSUMXX;
        GoodRegion[i5] = GoodRegion[i5] + BadRegion[BLOBSUMXX];
        int i6 = BLOBSUMYY;
        GoodRegion[i6] = GoodRegion[i6] + BadRegion[BLOBSUMYY];
        int i7 = BLOBSUMXY;
        GoodRegion[i7] = GoodRegion[i7] + BadRegion[BLOBSUMXY];
        GoodRegion[BLOBMINX] = Math.min(GoodRegion[BLOBMINX], BadRegion[BLOBMINX]);
        GoodRegion[BLOBMAXX] = Math.max(GoodRegion[BLOBMAXX], BadRegion[BLOBMAXX]);
        GoodRegion[BLOBMINY] = Math.min(GoodRegion[BLOBMINY], BadRegion[BLOBMINY]);
        GoodRegion[BLOBMAXY] = Math.max(GoodRegion[BLOBMAXY], BadRegion[BLOBMAXY]);
        System.arraycopy(GoodRegion, 0, RegionData[GoodLabel], 0, BLOBDATACOUNT);
    }

    public static int SubsumptionChain(int x) {
        return SubsumptionChain(x, 0);
    }

    public static int SubsumptionChain(int x, int Print) {
        String Str = HttpUrl.FRAGMENT_ENCODE_SET;
        if (Print > 0) {
            Str = "Subsumption chain for " + x + ": ";
        }
        int Lastx = x;
        while (x > -1) {
            Lastx = x;
            if (Print > 0) {
                Str = Str + " " + x;
            }
            if (x == 0) {
                break;
            }
            x = SubsumedLabel[x];
        }
        if (Print > 0) {
            System.out.println(Str);
        }
        return Lastx;
    }

    public int BlobAnalysis(IplImage Src, int Col0, int Row0, int Cols, int Rows, int Border, int MinArea) {
        int Case;
        int LabelX;
        CvMat SrcMat = Src.asCvMat();
        int SrcCols = SrcMat.cols();
        int SrcRows = SrcMat.rows();
        if (Col0 < 0) {
            Col0 = 0;
        }
        if (Row0 < 0) {
            Row0 = 0;
        }
        if (Cols < 0) {
            Cols = SrcCols;
        }
        if (Rows < 0) {
            Rows = SrcRows;
        }
        if (Col0 + Cols > SrcCols) {
            Cols = SrcCols - Col0;
        }
        if (Row0 + Rows > SrcRows) {
            Rows = SrcRows - Row0;
        }
        if (Cols > BLOBCOLCOUNT || Rows > BLOBROWCOUNT) {
            System.out.println("Error in Class Blobs: Image too large: Edit Blobs.java");
            System.exit(666);
            return 0;
        }
        int FillColor = Border > 0 ? 1 : 0;
        this.LabelD = 0;
        this.LabelC = 0;
        this.LabelB = 0;
        this.LabelA = 0;
        int i = FillColor;
        this.ColorD = i;
        this.ColorC = i;
        this.ColorB = i;
        this.ColorA = i;
        for (int k = 0; k < BLOBTOTALCOUNT; k++) {
            SubsumedLabel[k] = -1;
        }
        MaxLabel = 0;
        double[] BorderRegion = RegionData[0];
        BorderRegion[BLOBLABEL] = 0.0d;
        BorderRegion[BLOBPARENT] = -1.0d;
        BorderRegion[BLOBAREA] = Rows + Cols + 4;
        BorderRegion[BLOBCOLOR] = FillColor;
        BorderRegion[BLOBSUMX] = ((0.5d * ((2.0d + ((double) Cols)) * (((double) Cols) - 1.0d))) - ((double) Rows)) - 1.0d;
        BorderRegion[BLOBSUMY] = ((0.5d * ((2.0d + ((double) Rows)) * (((double) Rows) - 1.0d))) - ((double) Cols)) - 1.0d;
        BorderRegion[BLOBMINX] = -1.0d;
        BorderRegion[BLOBMINY] = -1.0d;
        BorderRegion[BLOBMAXX] = ((double) Cols) + 1.0d;
        BorderRegion[BLOBMAXY] = ((double) Rows) + 1.0d;
        System.arraycopy(BorderRegion, 0, RegionData[0], 0, BLOBDATACOUNT);
        for (int irow = Row0; irow < Row0 + Rows; irow++) {
            this.jrow = irow - Row0;
            for (int icol = Col0; icol < Col0 + Cols; icol++) {
                this.jcol = icol - Col0;
                int i2 = FillColor;
                this.ColorC = i2;
                this.ColorB = i2;
                this.ColorA = i2;
                this.LabelD = 0;
                this.LabelC = 0;
                this.LabelB = 0;
                this.LabelA = 0;
                this.ColorD = (int) SrcMat.get(this.jrow, this.jcol);
                if (this.jrow == 0 || this.jcol == 0) {
                    if (this.jcol > 0) {
                        this.ColorC = (int) SrcMat.get(this.jrow, this.jcol - 1);
                        this.LabelC = LabelMat[this.jrow][this.jcol - 1];
                    }
                    if (this.jrow > 0) {
                        this.ColorB = (int) SrcMat.get(this.jrow - 1, this.jcol);
                        this.LabelB = LabelMat[this.jrow - 1][this.jcol];
                    }
                } else {
                    this.ColorA = (int) SrcMat.get(this.jrow - 1, this.jcol - 1);
                    if (this.ColorA > 0) {
                        this.ColorA = 1;
                    }
                    this.ColorB = (int) SrcMat.get(this.jrow - 1, this.jcol);
                    if (this.ColorB > 0) {
                        this.ColorB = 1;
                    }
                    this.ColorC = (int) SrcMat.get(this.jrow, this.jcol - 1);
                    if (this.ColorC > 0) {
                        this.ColorC = 1;
                    }
                    this.LabelA = LabelMat[this.jrow - 1][this.jcol - 1];
                    this.LabelB = LabelMat[this.jrow - 1][this.jcol];
                    this.LabelC = LabelMat[this.jrow][this.jcol - 1];
                }
                if (this.ColorA > 0) {
                    this.ColorA = 1;
                }
                if (this.ColorB > 0) {
                    this.ColorB = 1;
                }
                if (this.ColorC > 0) {
                    this.ColorC = 1;
                }
                if (this.ColorD > 0) {
                    this.ColorD = 1;
                }
                if (this.ColorA == this.ColorB) {
                    if (this.ColorC == this.ColorD) {
                        Case = this.ColorA == this.ColorC ? 1 : 2;
                    } else {
                        Case = this.ColorA == this.ColorC ? 5 : 6;
                    }
                } else if (this.ColorC == this.ColorD) {
                    Case = this.ColorA == this.ColorC ? 3 : 4;
                } else {
                    Case = this.ColorA == this.ColorC ? 7 : 8;
                }
                if (Case == 1) {
                    OldRegion(this.LabelC, -1, -1);
                } else if (Case == 2 || Case == 3) {
                    OldRegion(this.LabelC, this.LabelB, this.LabelC);
                } else if (Case == 5 || Case == 8) {
                    if ((this.jrow == Rows || this.jcol == Cols) && this.ColorD == FillColor) {
                        OldRegion(0, -1, -1);
                    } else {
                        NewRegion(this.LabelB);
                    }
                } else if (Case == 6 || Case == 7) {
                    OldRegion(this.LabelB, this.LabelB, this.LabelC);
                } else {
                    int LabelBRoot = SubsumptionChain(this.LabelB);
                    int LabelCRoot = SubsumptionChain(this.LabelC);
                    int LabelRoot = Math.min(LabelBRoot, LabelCRoot);
                    if (LabelBRoot < LabelCRoot) {
                        OldRegion(this.LabelB, -1, -1);
                        LabelX = this.LabelC;
                    } else {
                        OldRegion(this.LabelC, -1, -1);
                        LabelX = this.LabelB;
                    }
                    while (LabelRoot < LabelX) {
                        int NextLabelX = SubsumedLabel[LabelX];
                        SubsumedLabel[LabelX] = LabelRoot;
                        LabelX = NextLabelX;
                    }
                }
                if ((this.jrow == Rows || this.jcol == Cols) && this.ColorD == FillColor) {
                    if (this.jcol < Cols) {
                        if (this.ColorC != FillColor) {
                            SubsumedLabel[SubsumptionChain(this.LabelB)] = 0;
                        }
                    } else if (this.jrow < Rows && this.ColorB != FillColor) {
                        SubsumedLabel[SubsumptionChain(this.LabelC)] = 0;
                    }
                    OldRegion(0, -1, -1);
                }
                LabelMat[this.jrow][this.jcol] = this.LabelD;
            }
        }
        int Offset = 0;
        for (int Label = 1; Label <= MaxLabel; Label++) {
            if (SubsumedLabel[Label] > -1) {
                Offset++;
            }
            CondensationMap[Label] = Label - Offset;
        }
        for (int Label2 = 1; Label2 <= MaxLabel; Label2++) {
            int BetterLabel = SubsumptionChain(Label2);
            if (BetterLabel != Label2) {
                Subsume(BetterLabel, Label2, 1);
            }
        }
        int NewMaxLabel = 0;
        for (int OldLabel = 1; OldLabel <= MaxLabel; OldLabel++) {
            if (SubsumedLabel[OldLabel] < 0) {
                double[] OldRegion = RegionData[OldLabel];
                int OldParent = (int) OldRegion[BLOBPARENT];
                int NewLabel = CondensationMap[OldLabel];
                int NewParent = SubsumptionChain(OldParent);
                int NewParent2 = CondensationMap[NewParent];
                OldRegion[BLOBLABEL] = NewLabel;
                OldRegion[BLOBPARENT] = NewParent2;
                System.arraycopy(OldRegion, 0, RegionData[NewLabel], 0, BLOBDATACOUNT);
                NewMaxLabel = NewLabel;
            }
        }
        for (int Label3 = NewMaxLabel + 1; Label3 <= MaxLabel; Label3++) {
            ResetRegion(Label3);
        }
        MaxLabel = NewMaxLabel;
        for (int Label4 = MaxLabel; Label4 > 0; Label4--) {
            double[] ThisRegion = RegionData[Label4];
            int ThisArea = (int) ThisRegion[BLOBAREA];
            if (ThisArea < MinArea) {
                int ThisParent = (int) ThisRegion[BLOBPARENT];
                SubsumedLabel[Label4] = ThisParent;
            } else {
                SubsumedLabel[Label4] = -1;
            }
        }
        int Offset2 = 0;
        for (int Label5 = 1; Label5 <= MaxLabel; Label5++) {
            if (SubsumedLabel[Label5] > -1) {
                Offset2++;
            }
            CondensationMap[Label5] = Label5 - Offset2;
        }
        for (int Label6 = 1; Label6 <= MaxLabel; Label6++) {
            int BetterLabel2 = SubsumptionChain(Label6);
            if (BetterLabel2 != Label6) {
                Subsume(BetterLabel2, Label6, -1);
            }
        }
        for (int OldLabel2 = 1; OldLabel2 <= MaxLabel; OldLabel2++) {
            if (SubsumedLabel[OldLabel2] < 0) {
                double[] OldRegion2 = RegionData[OldLabel2];
                int OldParent2 = (int) OldRegion2[BLOBPARENT];
                int NewLabel2 = CondensationMap[OldLabel2];
                int NewParent3 = SubsumptionChain(OldParent2);
                int NewParent4 = CondensationMap[NewParent3];
                OldRegion2[BLOBLABEL] = NewLabel2;
                OldRegion2[BLOBPARENT] = NewParent4;
                System.arraycopy(OldRegion2, 0, RegionData[NewLabel2], 0, BLOBDATACOUNT);
                NewMaxLabel = NewLabel2;
            }
        }
        for (int Label7 = NewMaxLabel + 1; Label7 <= MaxLabel; Label7++) {
            ResetRegion(Label7);
        }
        MaxLabel = NewMaxLabel;
        for (int Label8 = 0; Label8 <= MaxLabel; Label8++) {
            double[] ThisRegion2 = RegionData[Label8];
            double Area = ThisRegion2[BLOBAREA];
            double SumX = ThisRegion2[BLOBSUMX];
            double SumY = ThisRegion2[BLOBSUMY];
            double SumXX = ThisRegion2[BLOBSUMXX];
            double SumYY = ThisRegion2[BLOBSUMYY];
            double SumXY = ThisRegion2[BLOBSUMXY];
            double SumX2 = SumX / Area;
            double SumY2 = SumY / Area;
            double SumXX2 = SumXX / Area;
            double SumYY2 = SumYY / Area;
            double SumXY2 = SumXY / Area;
            double SumXX3 = SumXX2 - (SumX2 * SumX2);
            double SumYY3 = SumYY2 - (SumY2 * SumY2);
            double SumXY3 = SumXY2 - (SumX2 * SumY2);
            if (SumXY3 > -1.0E-14d && SumXY3 < 1.0E-14d) {
                SumXY3 = 0.0d;
            }
            ThisRegion2[BLOBSUMX] = SumX2;
            ThisRegion2[BLOBSUMY] = SumY2;
            ThisRegion2[BLOBSUMXX] = SumXX3;
            ThisRegion2[BLOBSUMYY] = SumYY3;
            ThisRegion2[BLOBSUMXY] = SumXY3;
            System.arraycopy(ThisRegion2, 0, RegionData[Label8], 0, BLOBDATACOUNT);
        }
        double[] BorderRegion2 = RegionData[0];
        int i3 = BLOBSUMXX;
        int i4 = BLOBSUMYY;
        BorderRegion2[BLOBSUMXY] = 0.0d;
        BorderRegion2[i4] = 0.0d;
        BorderRegion2[i3] = 0.0d;
        System.arraycopy(BorderRegion2, 0, RegionData[0], 0, BLOBDATACOUNT);
        return MaxLabel;
    }

    public static void SortRegions(int Col) {
        for (int i = 0; i < MaxLabel; i++) {
            for (int j = i + 1; j <= MaxLabel; j++) {
                iProperty = RegionData[i];
                jProperty = RegionData[j];
                iField = iProperty[Col];
                jField = jProperty[Col];
                if (iField > jField) {
                    RegionData[i] = jProperty;
                    RegionData[j] = iProperty;
                }
            }
        }
    }
}

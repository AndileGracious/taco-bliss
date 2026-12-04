[tacos-diagram (44).drawio](https://github.com/user-attachments/files/35847201/tacos-diagram.44.drawio)# Taco Bliss

## Description of the Project

- Taco Bliss is a console ap that lets a customer build their own taco order.
- The customers choose a taco or a drink or chips and salsa or all at the same time, then checks out and gets a receipt.
- This reduces the workload for the workers by since they wont have to write orders on paper.
- It solves the problem of messy orders by keeping the order in one place and saving each receipt as a dated file.


## Class Diagram

<!-- OPTIONAL. Only when the project asks for one (Capstone 2 onward). Export the diagram as a PNG into the
     images folder and keep the line below. If your project has no class diagram, delete this whole section,
     heading included. -->[tacos-diagram (44).drawio](https://github.com/user-attachments/files/35847294/tacos-diagram.44.drawio)


![Class Diagram](images/class-diagram.png)
[Uploading tacos-diagram (44).drawio…]()<mxfile host="app.diagrams.net">
  <diagram id="C5RBs43oDa-KdzZeNtuy" name="Page-1">
    <mxGraphModel dx="1933" dy="1879" grid="1" gridSize="10" guides="1" tooltips="1" connect="1" arrows="1" fold="1" page="1" pageScale="1" pageWidth="827" pageHeight="1169" math="0" shadow="0">
      <root>
        <mxCell id="WIyWlLk6GJQsqaUBKTNV-0" />
        <mxCell id="WIyWlLk6GJQsqaUBKTNV-1" parent="WIyWlLk6GJQsqaUBKTNV-0" />
        <mxCell id="_XP90sSOzrFHt7BpI_G2-83" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="zkfFHV4jXpPFQw0GAbJ--0" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.5;exitY=1;exitDx=0;exitDy=0;entryX=0.5;entryY=0;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="_XP90sSOzrFHt7BpI_G2-15">
          <mxGeometry relative="1" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--0" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=26;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Drink" vertex="1">
          <mxGeometry height="142" width="220" x="560" y="-260" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--1" parent="zkfFHV4jXpPFQw0GAbJ--0" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="- size: String" vertex="1">
          <mxGeometry height="26" width="220" y="26" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--2" parent="zkfFHV4jXpPFQw0GAbJ--0" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- flavor: String" vertex="1">
          <mxGeometry height="26" width="220" y="52" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--4" parent="zkfFHV4jXpPFQw0GAbJ--0" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="220" y="78" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--5" parent="zkfFHV4jXpPFQw0GAbJ--0" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+ Drink( size: String, flavor: String)" vertex="1">
          <mxGeometry height="26" width="220" y="86" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-71" parent="zkfFHV4jXpPFQw0GAbJ--0" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getPrice(): BigDecimal" vertex="1">
          <mxGeometry height="30" width="220" y="112" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-87" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="zkfFHV4jXpPFQw0GAbJ--6" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.25;exitY=0;exitDx=0;exitDy=0;entryX=0.75;entryY=1;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=none;endFill=0;startArrow=diamondThin;startFill=0;" target="_XP90sSOzrFHt7BpI_G2-15">
          <mxGeometry relative="1" x="0.0011" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-165" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="zkfFHV4jXpPFQw0GAbJ--6" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0;exitY=0.75;exitDx=0;exitDy=0;entryX=0.75;entryY=0;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=diamondThin;endFill=0;" target="_XP90sSOzrFHt7BpI_G2-156">
          <mxGeometry relative="1" x="-0.0012" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-166" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="zkfFHV4jXpPFQw0GAbJ--6" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.5;exitY=1;exitDx=0;exitDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=none;endFill=0;startArrow=block;startFill=0;" target="_XP90sSOzrFHt7BpI_G2-153">
          <mxGeometry relative="1" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--6" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=60;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Order" vertex="1">
          <mxGeometry height="320" width="190" x="560" y="610" as="geometry">
            <mxRectangle height="26" width="160" x="130" y="380" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-40" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="-items:List&amp;lt;MenuItem&amp;gt;" vertex="1">
          <mxGeometry height="30" width="190" y="60" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--9" parent="zkfFHV4jXpPFQw0GAbJ--6" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="46" width="190" y="90" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-14" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ Order()" vertex="1">
          <mxGeometry height="30" width="190" y="136" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-22" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getTotal(): BigDecimal" vertex="1">
          <mxGeometry height="30" width="190" y="166" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-120" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ isEmpty(): boolean" vertex="1">
          <mxGeometry height="30" width="190" y="196" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-119" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ addItem(item: MenuItem): void" vertex="1">
          <mxGeometry height="30" width="190" y="226" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-174" parent="zkfFHV4jXpPFQw0GAbJ--6" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getDescription" vertex="1">
          <mxGeometry height="30" width="190" y="256" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--17" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="&lt;&lt;Abstract&gt;&gt;&#xa;Topping" vertex="1">
          <mxGeometry height="264" width="230" x="-610" y="98" as="geometry">
            <mxRectangle height="26" width="160" x="550" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--20" parent="zkfFHV4jXpPFQw0GAbJ--17" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- name: String" vertex="1">
          <mxGeometry height="26" width="230" y="50" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--23" parent="zkfFHV4jXpPFQw0GAbJ--17" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="230" y="76" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--24" parent="zkfFHV4jXpPFQw0GAbJ--17" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+Topping( name: String)" vertex="1">
          <mxGeometry height="26" width="230" y="84" as="geometry" />
        </mxCell>
        <mxCell id="zkfFHV4jXpPFQw0GAbJ--25" parent="zkfFHV4jXpPFQw0GAbJ--17" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;fontStyle=2" value="+getPrice(size: String): BigDecimal" vertex="1">
          <mxGeometry height="50" width="230" y="110" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-176" parent="zkfFHV4jXpPFQw0GAbJ--17" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getDescription()" vertex="1">
          <mxGeometry height="30" width="230" y="160" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-82" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-7" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.5;exitY=1;exitDx=0;exitDy=0;entryX=0.5;entryY=0;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="_XP90sSOzrFHt7BpI_G2-15">
          <mxGeometry relative="1" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-7" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=26;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="ChipsAndSalsa" vertex="1">
          <mxGeometry height="146" width="340" x="10" y="-258" as="geometry">
            <mxRectangle height="26" width="160" x="130" y="380" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-9" parent="_XP90sSOzrFHt7BpI_G2-7" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- salsaType: String" vertex="1">
          <mxGeometry height="26" width="340" y="26" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-10" parent="_XP90sSOzrFHt7BpI_G2-7" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="340" y="52" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-12" parent="_XP90sSOzrFHt7BpI_G2-7" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+ ChipsAndSalsa( salsaType: String)" vertex="1">
          <mxGeometry height="26" width="340" y="60" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-144" parent="_XP90sSOzrFHt7BpI_G2-7" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ getPrice(): BigDecimal" vertex="1">
          <mxGeometry height="30" width="340" y="86" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-178" parent="_XP90sSOzrFHt7BpI_G2-7" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="&lt;div&gt;+getDescription()&lt;/div&gt;" vertex="1">
          <mxGeometry height="30" width="340" y="116" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-15" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=2;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="&lt;&lt;Abstract&gt;&gt;&#xa;MenuItem" vertex="1">
          <mxGeometry height="168" width="200" x="210" y="226" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-18" parent="_XP90sSOzrFHt7BpI_G2-15" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-23" parent="_XP90sSOzrFHt7BpI_G2-15" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+MenuItem()" vertex="1">
          <mxGeometry height="30" width="200" y="58" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-99" parent="_XP90sSOzrFHt7BpI_G2-15" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="&lt;i&gt;+getPrice(): BigDecimal&lt;/i&gt;" vertex="1">
          <mxGeometry height="30" width="200" y="88" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-175" parent="_XP90sSOzrFHt7BpI_G2-15" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getDescription()" vertex="1">
          <mxGeometry height="30" width="200" y="118" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-76" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-30" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.75;exitY=0;exitDx=0;exitDy=0;entryX=0.5;entryY=1;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="zkfFHV4jXpPFQw0GAbJ--17">
          <mxGeometry relative="1" x="0.0022" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-30" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="PremiumTopping" vertex="1">
          <mxGeometry height="210" width="200" x="-790" y="670" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-31" parent="_XP90sSOzrFHt7BpI_G2-30" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="- extra: boolean" vertex="1">
          <mxGeometry height="26" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-32" parent="_XP90sSOzrFHt7BpI_G2-30" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="76" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-34" parent="_XP90sSOzrFHt7BpI_G2-30" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+PremiumTopping(name: String, extra:boolean)" vertex="1">
          <mxGeometry height="40" width="200" y="84" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-95" parent="_XP90sSOzrFHt7BpI_G2-30" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="&lt;div&gt;&lt;i&gt;&lt;br&gt;&lt;/i&gt;&lt;/div&gt;&lt;div&gt;&lt;i&gt;+getPrice(size: String): BigDecimal&lt;/i&gt;&lt;/div&gt;" vertex="1">
          <mxGeometry height="30" width="200" y="124" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-98" parent="_XP90sSOzrFHt7BpI_G2-30" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ isExtra(): boolean" vertex="1">
          <mxGeometry height="30" width="200" y="154" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-77" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-35" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.25;exitY=0;exitDx=0;exitDy=0;entryX=0.5;entryY=1;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="zkfFHV4jXpPFQw0GAbJ--17">
          <mxGeometry relative="1" x="0.0021" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-35" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="RegularTopping" vertex="1">
          <mxGeometry height="168" width="200" x="-380" y="670" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-37" parent="_XP90sSOzrFHt7BpI_G2-35" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-39" parent="_XP90sSOzrFHt7BpI_G2-35" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getPrice(size: String):BigDecimal" vertex="1">
          <mxGeometry height="30" width="200" y="58" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-96" parent="_XP90sSOzrFHt7BpI_G2-35" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+RegularTopping(name:String)" vertex="1">
          <mxGeometry height="30" width="200" y="88" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-88" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-63" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=1;exitY=0.25;exitDx=0;exitDy=0;entryX=0.5;entryY=1;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="_XP90sSOzrFHt7BpI_G2-15">
          <mxGeometry relative="1" x="0.0039" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-91" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-63" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.25;exitY=0;exitDx=0;exitDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=none;endFill=0;startArrow=diamondThin;startFill=0;">
          <mxGeometry relative="1" x="0.0018" as="geometry">
            <mxPoint x="-400" y="360" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-63" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Taco" vertex="1">
          <mxGeometry height="340" width="300" x="-55" y="498" as="geometry">
            <mxRectangle height="26" width="160" x="550" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-64" parent="_XP90sSOzrFHt7BpI_G2-63" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="- shellType: String" vertex="1">
          <mxGeometry height="26" width="300" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-65" parent="_XP90sSOzrFHt7BpI_G2-63" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- size: String" vertex="1">
          <mxGeometry height="26" width="300" y="76" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-67" parent="_XP90sSOzrFHt7BpI_G2-63" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- covered: boolean&#xa;&#xa;- toppings: List&lt;Topping&gt;" vertex="1">
          <mxGeometry height="68" width="300" y="102" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-68" parent="_XP90sSOzrFHt7BpI_G2-63" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="300" y="170" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-69" parent="_XP90sSOzrFHt7BpI_G2-63" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+Taco(shellType:String, size: String, covered: boolean)&#xa;&#xa;+getDescrption()" vertex="1">
          <mxGeometry height="68" width="300" y="178" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-136" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-122" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0.5;exitY=0;exitDx=0;exitDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;">
          <mxGeometry relative="1" x="0.0168" as="geometry">
            <mxPoint x="-710.33" y="880" as="targetPoint" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-122" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Meat" vertex="1">
          <mxGeometry height="168" width="200" x="-810" y="1040" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-123" parent="_XP90sSOzrFHt7BpI_G2-122" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-124" parent="_XP90sSOzrFHt7BpI_G2-122" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ Meat(name: String, extra: boolean)" vertex="1">
          <mxGeometry height="30" width="200" y="58" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-125" parent="_XP90sSOzrFHt7BpI_G2-122" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ getPrice( size: String): BigDecimal" vertex="1">
          <mxGeometry height="30" width="200" y="88" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-177" parent="_XP90sSOzrFHt7BpI_G2-122" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getDescription()" vertex="1">
          <mxGeometry height="30" width="200" y="118" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-137" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-126" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0;exitY=0.25;exitDx=0;exitDy=0;entryX=1;entryY=1;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="_XP90sSOzrFHt7BpI_G2-30">
          <mxGeometry relative="1" x="0.0036" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-126" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Cheese" vertex="1">
          <mxGeometry height="168" width="200" x="-513" y="1040" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-127" parent="_XP90sSOzrFHt7BpI_G2-126" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-128" parent="_XP90sSOzrFHt7BpI_G2-126" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ Cheese(name: String, extra: boolean)" vertex="1">
          <mxGeometry height="30" width="200" y="58" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-129" parent="_XP90sSOzrFHt7BpI_G2-126" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getPrice(size: String): BigDecimal" vertex="1">
          <mxGeometry height="30" width="200" y="88" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-70" parent="WIyWlLk6GJQsqaUBKTNV-1" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+getPrice(): BigDecimal" vertex="1">
          <mxGeometry height="50" width="290" x="-50" y="756" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-135" parent="WIyWlLk6GJQsqaUBKTNV-1" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ addTopping(topping: Topping): void" vertex="1">
          <mxGeometry height="30" width="360" x="-130" y="800" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-139" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="Sauce" vertex="1">
          <mxGeometry height="168" width="200" x="-220" y="98" as="geometry">
            <mxRectangle height="26" width="160" x="230" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-140" parent="_XP90sSOzrFHt7BpI_G2-139" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="200" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-141" parent="_XP90sSOzrFHt7BpI_G2-139" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+Sauce(name: String)" vertex="1">
          <mxGeometry height="30" width="200" y="58" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-142" parent="WIyWlLk6GJQsqaUBKTNV-1" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+getPrice(size: String): BigDecimal" vertex="1">
          <mxGeometry height="30" width="200" x="-220" y="186" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-143" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-139" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0;exitY=0.5;exitDx=0;exitDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=block;endFill=0;" target="zkfFHV4jXpPFQw0GAbJ--24">
          <mxGeometry relative="1" x="0.0058" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-173" edge="1" parent="WIyWlLk6GJQsqaUBKTNV-1" source="_XP90sSOzrFHt7BpI_G2-153" style="edgeStyle=orthogonalEdgeStyle;rounded=0;orthogonalLoop=1;jettySize=auto;html=1;exitX=0;exitY=0.75;exitDx=0;exitDy=0;entryX=1;entryY=0;entryDx=0;entryDy=0;defaultLabelBackgroundColor=page;labelPadding=0 4;endArrow=none;endFill=0;startArrow=block;startFill=0;" target="_XP90sSOzrFHt7BpI_G2-170">
          <mxGeometry relative="1" x="-0.0021" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-153" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=26;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="ReceiptWriter" vertex="1">
          <mxGeometry height="138" width="240" x="535" y="1190" as="geometry">
            <mxRectangle height="26" width="160" x="130" y="380" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-154" parent="_XP90sSOzrFHt7BpI_G2-153" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="240" y="26" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-155" parent="_XP90sSOzrFHt7BpI_G2-153" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+ saveReceipt(order: Order): void" vertex="1">
          <mxGeometry height="26" width="240" y="34" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-156" parent="WIyWlLk6GJQsqaUBKTNV-1" style="swimlane;fontStyle=0;align=center;verticalAlign=top;childLayout=stackLayout;horizontal=1;startSize=50;horizontalStack=0;resizeParent=1;resizeLast=0;collapsible=1;marginBottom=0;rounded=0;shadow=0;strokeWidth=1;" value="UserInterface" vertex="1">
          <mxGeometry height="400" width="370" y="1000" as="geometry">
            <mxRectangle height="26" width="160" x="550" y="140" as="alternateBounds" />
          </mxGeometry>
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-157" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="- scanner: Scanner" vertex="1">
          <mxGeometry height="26" width="370" y="50" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-158" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="- order: Order" vertex="1">
          <mxGeometry height="26" width="370" y="76" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-159" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;rounded=0;shadow=0;html=0;" value="&#xa;" vertex="1">
          <mxGeometry height="30" width="370" y="102" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-160" parent="_XP90sSOzrFHt7BpI_G2-156" style="line;html=1;strokeWidth=1;align=left;verticalAlign=middle;spacingTop=-1;spacingLeft=3;spacingRight=3;rotatable=0;labelPosition=right;points=[];portConstraint=eastwest;" value="" vertex="1">
          <mxGeometry height="8" width="370" y="132" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-161" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;align=left;verticalAlign=top;spacingLeft=4;spacingRight=4;overflow=hidden;rotatable=0;points=[[0,0.5],[1,0.5]];portConstraint=eastwest;" value="+UserInterface()" vertex="1">
          <mxGeometry height="26" width="370" y="140" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-167" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ displayHomeScreen(): void" vertex="1">
          <mxGeometry height="30" width="370" y="166" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-168" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+displayOrderScreen(): void" vertex="1">
          <mxGeometry height="30" width="370" y="196" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-169" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+addTaco(): void" vertex="1">
          <mxGeometry height="30" width="370" y="226" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-170" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+addDrink(): void" vertex="1">
          <mxGeometry height="30" width="370" y="256" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-171" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ addChipsAndSalsa(): void" vertex="1">
          <mxGeometry height="30" width="370" y="286" as="geometry" />
        </mxCell>
        <mxCell id="_XP90sSOzrFHt7BpI_G2-172" parent="_XP90sSOzrFHt7BpI_G2-156" style="text;html=1;whiteSpace=wrap;strokeColor=none;fillColor=none;align=center;verticalAlign=middle;rounded=0;" value="+ checkout(): void" vertex="1">
          <mxGeometry height="30" width="370" y="316" as="geometry" />
        </mxCell>
      </root>
    </mxGraphModel>
  </diagram>
</mxfile>

https://app.diagrams.net/?libs=general;uml




## Features


- Home Screen with 1 New Order and 0 Exit
- Order Screen with Taco, Drink, Chips and Salsa, Checkout, and Cancel
- Taco with shell, size, covered, and extra meat and extra cheese
- Checkout that prints a receipt and saves it as a dated file in receipts folder
- Cancel that goes back to Home without saving

## User Stories

<!-- The stories you worked from, one per bullet, in the format you learned in Workbook 3b:
     As a [type of user], I want [some goal] so that [some reason].
     Same text as the cards on your GitHub project board. -->

     - As a customer, I want an option to add a taco to my order, so I can customize it.
     - As a customer, I want to be able to choose from different taco size options, so I have variety for different occasions.
     - As a customer, I want a meat section, so I can choose which meat I want and add extra if I need to.
     - As a customer, I want a cheese section, so I can choose whether to add cheese and add extra if I want.
     - As customer, I want a regular toppings list, so I can have variety to choose from.
     - As a customer, I want a list of sauces, so I can use different kinds to customize my tacos.
     - As a customer, I want the option to choose if my taco/burrito is covered, so I can create variety.
     - As a customer, I want a section for the taco shell type, so I can choose from different kinds.
     - As a customer, I want a premium toppings list, so I can choose from different kinds and add extra if I want.
     - As a customer, I want an option to add a drink to my order when I want just the drink.
     - As a customer, I want to be able to select the chips and salsa, so I can add variety to my order.
     - As a customer, I want to be able to checkout and have my order details displayed, so I can confirm the accuracy and proceed to pay or cancel.
     - As a customer, I want a receipt for each order, so I can keep records of how I spend my money.
     - As a customer, I want access to home screen, so I can navigate the options easily to place a new order.
     - As a customer, I want an order screen, so I can build and organize my orders one at a time.
     

## Setup

### Prerequisites

- Java 17 (Amazon Corretto), the version used in class.
- IntelliJ IDEA Community Edition: <https://www.jetbrains.com/idea/download/>



## Technologies Used

- Java 17
- IntelliJ IDEA
<!-- Add anything else you used: a library, Maven plugins, an external tool. For a console app this list is short. That is fine. -->

## Demo


![Main menu](images/menu.png)
<img width="1823" height="989" alt="Screenshot 2026-12-03 175718" src="https://github.com/user-attachments/assets/f015d84b-54b4-4d9e-89fe-5994b04faff8" />
<img width="1776" height="1001" alt="Screenshot 2026-12-03 175741" src="https://github.com/user-attachments/assets/2382c6de-478c-4c7b-8978-efd635afa439" />




## A piece of code I am proud of

<!-- Paste one short block of your own code (5 to 15 lines) between the three backticks, then write two
     or three sentences: what it does and why you chose to write it that way. This is what you show on
     demo day and what you talk about in an interview. -->

```java

```

## Future Work


- To do bonus


## Resources

<!-- What helped you: the workbook, the week's hub pages, a tutorial, a documentation page. Real links. -->

- Java YearUp Fall 2026 hub: <https://raymaroun.github.io/yearup-java-fall2026/>


## Author


 **ANDILE NCUBE**

## Thanks

<!-- Optional. The people who helped: the instructor, a classmate who debugged with you, a mentor. -->

- Thank you to Raymond for being an amazing instructor.
- Thank you to Walter for tutoring me.
- Thank you to my classmate Tony for helping me.

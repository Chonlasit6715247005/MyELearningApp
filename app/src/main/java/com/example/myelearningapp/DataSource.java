package com.example.myelearningapp;



import java.util.ArrayList;
import java.util.List;

public class DataSource {

    public static List<Component> getAllComponents() {
        List<Component> components = new ArrayList<>();

        // --- Transistors ---
        String npnLongDesc = "ทรานซิสเตอร์ชนิด NPN (N-P-N Bipolar Junction Transistor) เป็นอุปกรณ์สารกึ่งตัวนำที่ใช้สำหรับขยายสัญญาณหรือเป็นสวิตช์อิเล็กทรอนิกส์ ประกอบด้วยชั้นสารกึ่งตัวนำชนิด N สองชั้นประกบชั้นสารกึ่งตัวนำชนิด P ที่บางมากไว้ตรงกลาง การทำงานจะควบคุมกระแสหลัก (Collector-Emitter) ด้วยกระแสขนาดเล็กที่ขาเบส (Base)";
        String npnParams = "• Vce (max): 40V\n• Ic (max): 200mA\n• hFE (Gain): 100 - 300\n• Power Dissipation: 625mW";
        components.add(new Component("NPN Bipolar Junction Transistor", "Transistors", "ใช้สำหรับขยายสัญญาณและเป็นสวิตช์ทั่วไป",
                npnLongDesc,
                npnParams,
                R.drawable.npn,
                R.drawable.npnwork

        ));
        String pnpLongDesc = "ทรานซิสเตอร์ชนิด PNP (P-N-P Bipolar Junction Transistor) เป็นอุปกรณ์สารกึ่งตัวนำที่ใช้ในการขยายสัญญาณหรือเป็นสวิตช์อิเล็กทรอนิกส์ ประกอบด้วยชั้นสารกึ่งตัวนำชนิด P สองชั้น ประกบชั้นสารกึ่งตัวนำชนิด N ที่บางมากไว้ตรงกลาง การทำงานจะควบคุมกระแสหลัก (Collector-Emitter) ด้วยกระแสขนาดเล็กที่ขาเบส (Base) โดยขาเบสต้องมีแรงดันต่ำกว่าขาอีมิทเตอร์เพื่อให้กระแสไหลได้";
        String pnpParams = "• Vce (max): -40V\n• Ic (max): -200mA\n• hFE (Gain): 100 - 300\n• Power Dissipation: 625mW";
        components.add(new Component(
                "PNP Bipolar Junction Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณและเป็นสวิตช์ทั่วไป",
                pnpLongDesc,
                pnpParams,
                R.drawable.pnp,
                R.drawable.pnpwork
        ));
        String nmosLongDesc = "ทรานซิสเตอร์ชนิด nMOS (n-Channel Metal-Oxide-Semiconductor) แบบ Small Signal เป็นอุปกรณ์สารกึ่งตัวนำที่ควบคุมด้วยแรงดันที่ขา Gate ใช้สำหรับงานขยายสัญญาณขนาดเล็กและงานสวิตช์ กระแสจะไหลจาก Drain ไป Source เมื่อแรงดัน Gate สูงกว่า Threshold";

        String nmosParams = "• Vds (max): 20V\n• Id (max): 50mA\n• Vgs(th): 1 - 3V\n• Power Dissipation: 200mW";

        components.add(new Component(
                "Small Signal nMOS Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณขนาดเล็กและงานสวิตช์ทั่วไป",
                nmosLongDesc,
                nmosParams,
                R.drawable.nmos,
                R.drawable.nmoswork
        ));
        String pmosLongDesc = "ทรานซิสเตอร์ชนิด pMOS (p-Channel Metal-Oxide-Semiconductor) แบบ Small Signal เป็นอุปกรณ์สารกึ่งตัวนำที่ควบคุมด้วยแรงดันที่ขา Gate ใช้สำหรับงานขยายสัญญาณขนาดเล็กและงานสวิตช์ กระแสจะไหลจาก Source ไป Drain เมื่อแรงดัน Gate ต่ำกว่า Threshold";

        String pmosParams = "• Vds (max): -20V\n• Id (max): -50mA\n• Vgs(th): -1 ถึง -3V\n• Power Dissipation: 200mW";

        components.add(new Component(
                "Small Signal pMOS Transistor",
                "Transistors",
                "ใช้สำหรับขยายสัญญาณขนาดเล็กและงานสวิตช์ทั่วไป",
                pmosLongDesc,
                pmosParams,
                R.drawable.pmos,
                R.drawable.pmoswork
        ));




        // --- Diodes ---
        String ledLongDesc = "ไดโอดเปล่งแสง (Light Emitting Diode) เป็นอุปกรณ์สารกึ่งตัวนำชนิดพิเศษ ที่จะเปลี่ยนพลังงานไฟฟ้าเป็นพลังงานแสงโดยตรง แสงจะเกิดขึ้นเมื่อมีอิเล็กตรอนเคลื่อนที่ผ่านรอยต่อ P-N ของไดโอด มีสีหลากหลายขึ้นอยู่กับวัสดุที่ใช้ทำสารกึ่งตัวนำ";
        String ledParams = "• Forward Voltage: 1.8V - 3.3V\n• Forward Current (typ): 20mA\n• Luminous Intensity: ~150 mcd\n• Wavelength: 470nm - 625nm";
        components.add(new Component("Light Emitting Diode (LED)", "Diodes", "ไดโอดเปล่งแสงเมื่อมีกระแสไหลผ่าน",
                ledLongDesc,
                ledParams,
                R.drawable.led,
                R.drawable.ledwork

        ));
        String rgbLedLongDesc = "RGB LED เป็น LED ที่รวมหลอดย่อย 3 สี คือ แดง (R), เขียว (G), และน้ำเงิน (B) ไว้ในตัวเดียว สามารถผสมสีได้หลากหลายด้วยการปรับความสว่างของแต่ละสี ใช้ในงานแสดงผล, ป้ายไฟ, และงานตกแต่ง";

        String rgbLedParams = "• Forward Voltage (Vf):\n   - Red: 1.8V - 2.2V\n   - Green: 2.8V - 3.3V\n   - Blue: 2.8V - 3.3V\n• Forward Current (If): 20mA ต่อสี\n• ประเภทขา: Common Anode / Common Cathode";

        components.add(new Component(
                "RGB LED",
                "Diodes",
                "LED รวม 3 สี (แดง เขียว น้ำเงิน) สำหรับการแสดงผลหลายสี",
                rgbLedLongDesc,
                rgbLedParams,
                R.drawable.ledrgb,
                R.drawable.ledrgbwork
        ));



        // เพิ่มข้อมูลอื่นๆ ที่นี่


        String zenerLongDesc = "ซีเนอร์ไดโอดเป็นไดโอดชนิดพิเศษที่ออกแบบมาให้นำกระแสในทิศทางย้อนกลับ (Reverse Bias) ได้เมื่อแรงดันถึงค่าที่กำหนด เรียกว่า 'แรงดันซีเนอร์' (Zener Voltage) คุณสมบัตินี้ทำให้มันนิยมใช้ในวงจรรักษาระดับแรงดัน (Voltage Regulator) ให้คงที่";
        String zenerParams = "• Zener Voltage (Vz): 2.4V - 200V\n• Power Dissipation (Pz): 400mW - 5W\n• Zener Current (Iz): กระแสที่ไหลผ่านขณะ breakdown";

        components.add(new Component(
                "Zener Diode",                                   // 1. Name: ชื่ออุปกรณ์
                "Diodes",                                        // 2. Category: หมวดหมู่
                "ใช้รักษาระดับแรงดันไฟฟ้าให้คงที่",                 // 3. Short Description
                zenerLongDesc,                                   // 4. Long Description (จากตัวแปร)
                zenerParams,                                     // 5. Parameters (จากตัวแปร)
                R.drawable.diodezener,                // 6. Symbol Image (อ้างอิงไฟล์ที่เราสร้าง)
                R.drawable.diodezenerwork                // 7. Circuit Image (อ้างอิงไฟล์ที่เราสร้าง)
        ));

        // --- Resistors ---
        String resistorLongDesc = "ตัวต้านทาน (Resistor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำหน้าที่จำกัดหรือควบคุมการไหลของกระแสไฟฟ้าในวงจร รวมถึงใช้แบ่งแรงดันและกำหนดค่ากระแสในวงจร มีหลายชนิด เช่น คาร์บอนฟิล์ม เมทัลฟิล์ม วายวาวด์ และแบบปรับค่าได้ (Potentiometer, Variable Resistor)";

        String resistorParams = "• ค่าความต้านทาน (Resistance): 1Ω – หลาย MΩ\n• ค่ากำลังไฟฟ้า (Power Rating): 1/8W, 1/4W, 1/2W, 1W, 2W, …\n• ค่าความคลาดเคลื่อน (Tolerance): ±1%, ±5%, ±10%\n• ชนิด: คาร์บอนฟิล์ม, เมทัลฟิล์ม, วายวาวด์, ปรับค่าได้";

        components.add(new Component(
                "Resistor",
                "Resistors",
                "อุปกรณ์ควบคุมกระแสและแบ่งแรงดันในวงจร",
                resistorLongDesc,
                resistorParams,
                R.drawable.resistor,
                R.drawable.resistorwork
        ));
        String potLongDesc = "โพเทนชิโอมิเตอร์ (Potentiometer หรือ Variable Resistor) เป็นตัวต้านทานที่สามารถปรับค่าความต้านทานได้ โดยทั่วไปมี 3 ขา ใช้สำหรับปรับแรงดัน แบ่งแรงดัน หรือควบคุมสัญญาณ เช่น ปรับระดับเสียงในเครื่องเสียง หรือปรับค่าความไวในวงจรอิเล็กทรอนิกส์";

        String potParams = "• ค่าความต้านทาน (Resistance Range): 100Ω – หลายร้อย kΩ\n• ค่ากำลังไฟฟ้า (Power Rating): 0.1W – 2W\n• ประเภท: Rotary Potentiometer, Slide Potentiometer, Trimmer\n• การใช้งาน: ตัวปรับระดับเสียง, ตัวควบคุมแรงดัน, ตัวปรับค่าเซนเซอร์";

        components.add(new Component(
                "Potentiometer (Variable Resistor)",
                "Resistors",
                "ตัวต้านทานปรับค่าได้ ใช้ควบคุมแรงดันหรือสัญญาณ",
                potLongDesc,
                potParams,
                R.drawable.potentiometer,
                R.drawable.potentiometerwork
        ));
        String ldrLongDesc = "ตัวต้านทานแสง (Photoresistor หรือ LDR: Light Dependent Resistor) เป็นตัวต้านทานที่ค่าความต้านทานจะเปลี่ยนแปลงตามความเข้มของแสง เมื่อแสงสว่างมากค่าความต้านทานจะลดลง และเมื่อแสงน้อยค่าความต้านทานจะสูงขึ้น นิยมใช้ในวงจรเปิด-ปิดไฟอัตโนมัติและระบบตรวจจับแสง";

        String ldrParams = "• Resistance in Dark: ~1MΩ หรือต่ำกว่า\n• Resistance in Light: ~1kΩ หรือต่ำกว่า (ที่แสง 10 lux)\n• Response Time: 20ms - 100ms\n• การใช้งาน: ระบบเปิดปิดไฟอัตโนมัติ, Light Sensor, Night Lamp";

        components.add(new Component(
                "Photoresistor (LDR)",
                "Resistors",
                "ตัวต้านทานที่เปลี่ยนค่าได้ตามความเข้มของแสง",
                ldrLongDesc,
                ldrParams,
                R.drawable.photoresistor,
                R.drawable.photoresistorwork
        ));

        //--- Capacitors ---
        String capLongDesc = "ตัวเก็บประจุ (Capacitor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำหน้าที่เก็บประจุไฟฟ้าในสนามไฟฟ้า ใช้กรองสัญญาณ, คัปปลิง/ดีคัปปลิง และกำหนดเวลาทำงานของวงจร อาจเป็นแบบ Ceramic, Film หรือ Mica";

        String capParams = "• Capacitance Range: pF ถึง μF\n• Voltage Rating: 10V – 1kV+\n• ประเภท: Ceramic, Film, Mica\n• ลักษณะ: ไม่กำหนดขั้ว (Non-Polarized)";

        components.add(new Component(
                "Capacitor",
                "Capacitors",
                "ตัวเก็บประจุไฟฟ้าแบบไม่กำหนดขั้ว ใช้กรองสัญญาณและเก็บพลังงาน",
                capLongDesc,
                capParams,
                R.drawable.capacitor,
                R.drawable.capacitorwork
        ));
        String polCapLongDesc = "ตัวเก็บประจุแบบมีขั้ว (Polarized Capacitor) มักอยู่ในรูปแบบ Electrolytic Capacitor ใช้สำหรับเก็บประจุไฟฟ้าปริมาณมาก มีค่า Capacitance สูง เหมาะสำหรับงานกรองไฟ, จ่ายพลังงานสำรอง และงาน Switching Power Supply ต้องต่อวงจรให้ถูกขั้ว (+/-)";

        String polCapParams = "• Capacitance Range: 0.1μF – หลายพัน μF\n• Voltage Rating: 6.3V – หลายร้อย V\n• ประเภท: Aluminum Electrolytic, Tantalum\n• หมายเหตุ: ต้องต่อให้ถูกขั้ว";

        components.add(new Component(
                "Polarized Capacitor (Electrolytic)",
                "Capacitors",
                "ตัวเก็บประจุไฟฟ้าแบบมีขั้ว เก็บประจุได้มาก เหมาะสำหรับงานกรองไฟ",
                polCapLongDesc,
                polCapParams,
                R.drawable.capacitorpolarized,
                R.drawable.capacitorpolarizedwork
        ));

        //--- Inductors ---
        String inductorLongDesc = "ตัวเหนี่ยวนำ (Inductor) เป็นอุปกรณ์อิเล็กทรอนิกส์แบบพาสซีฟ ทำจากขดลวดทองแดงพันรอบแกน (อากาศ เฟอร์ไรต์ หรือเหล็ก) มีคุณสมบัติในการเก็บพลังงานในรูปสนามแม่เหล็กเมื่อมีกระแสไหลผ่าน ใช้ในวงจรกรองความถี่, จ่ายไฟ (Power Supply), และวงจรจูนความถี่";

        String inductorParams = "• Inductance Range: μH – H\n• กระแสสูงสุด (Rated Current): 10mA – หลายสิบ A\n• ค่าความต้านทานกระแสตรง (DCR): ต่ำสุด ~mΩ\n• ประเภท: Air Core, Ferrite Core, Iron Core, Toroidal";

        components.add(new Component(
                "Inductor",
                "Inductors",
                "อุปกรณ์เก็บพลังงานในสนามแม่เหล็ก ใช้กรองและจูนสัญญาณ",
                inductorLongDesc,
                inductorParams,
                R.drawable.inductor,
                R.drawable.inductorwork
        ));

        //--- ICs ---
        String ic555LongDesc = "IC 555 Timer เป็นวงจรรวมที่ใช้สำหรับสร้างสัญญาณนาฬิกา (Timer), การหน่วงเวลา (Delay), Oscillator และ PWM นิยมใช้มากที่สุดในงานอิเล็กทรอนิกส์";
        String ic555Params = "• Supply Voltage: 4.5V – 15V\n• Output Current: 200mA (max)\n• Modes: Monostable, Astable, Bistable";
        components.add(new Component(
                "555 Timer",
                "ICs",
                "ไอซีสร้างเวลาและสัญญาณนาฬิกา",
                ic555LongDesc,
                ic555Params,
                R.drawable.ictimer555,
                R.drawable.ictimer555work
        ));
        String ic741LongDesc = "IC 741 Operational Amplifier (Op-Amp) เป็นวงจรขยายสัญญาณเชิงเส้นที่ใช้กันแพร่หลาย ใช้ในวงจรขยายแรงดัน, ฟิลเตอร์, ตัวเปรียบเทียบ และวงจรทางคณิตศาสตร์";
        String ic741Params = "• Supply Voltage: ±5V ถึง ±18V\n• Input Offset Voltage: ~2mV\n• Slew Rate: 0.5V/µs";
        components.add(new Component(
                "741 Operational Amplifier",
                "ICs",
                "ออปแอมป์ยอดนิยม ใช้ในงานขยายสัญญาณ",
                ic741LongDesc,
                ic741Params,
                R.drawable.icoperationalamplifier741,
                R.drawable.icoperationalamplifier741work
        ));
        String icLm339LongDesc = "IC LM339 Quad Comparator เป็นวงจรเปรียบเทียบแรงดันจำนวน 4 ตัวในแพ็กเกจเดียว ใช้ตรวจจับแรงดัน, เซนเซอร์ และวงจรควบคุม";
        String icLm339Params = "• Supply Voltage: 2V – 36V\n• Number of Comparators: 4\n• Output: Open Collector";
        components.add(new Component(
                "LM339 Quad Comparator",
                "ICs",
                "ตัวเปรียบเทียบแรงดัน 4 ช่อง",
                icLm339LongDesc,
                icLm339Params,
                R.drawable.icquadlm339,
                R.drawable.icquadlm339work
        ));
        String icLm393LongDesc = "IC LM393 Dual Comparator เป็นวงจรเปรียบเทียบแรงดันแบบ Dual (2 ช่อง) ใช้งานง่าย ประหยัดพลังงาน นิยมใช้ในวงจรเซนเซอร์";
        String icLm393Params = "• Supply Voltage: 2V – 36V\n• Number of Comparators: 2\n• Output: Open Collector";
        components.add(new Component(
                "LM393 Dual Comparator",
                "ICs",
                "ตัวเปรียบเทียบแรงดัน 2 ช่อง",
                icLm393LongDesc,
                icLm393Params,
                R.drawable.icduallm393,
                R.drawable.icduallm393work
        ));
        String ic4n35LongDesc = "IC 4N35 Optocoupler เป็นอุปกรณ์แยกสัญญาณด้วยแสงภายในแพ็กเกจเดียว ประกอบด้วย LED อินฟราเรดและทรานซิสเตอร์โฟโต ใช้สำหรับแยกวงจรควบคุมกับวงจรกำลัง";
        String ic4n35Params = "• Isolation Voltage: 5kV\n• Input LED Forward Current: 10mA\n• Output Transistor Collector Current: 50mA";
        components.add(new Component(
                "4N35 Optocoupler",
                "ICs",
                "ออปโตคัปเปลอร์ แยกสัญญาณไฟฟ้าด้วยแสง",
                ic4n35LongDesc,
                ic4n35Params,
                R.drawable.icoptocoupler4n35,
                R.drawable.icoptocoupler4n35work
        ));



        return components;
    }
}
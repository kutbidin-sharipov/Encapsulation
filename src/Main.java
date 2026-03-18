//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
void main() {
  Person person1 = new Person();
  person1.setNamePerson("Kutbidin");
  person1.setAge(19);
  person1.setHeight(1.80);

  Person person2  = new Person();
  person2.setNamePerson("Aziz");
  person2.setAge(30);
  person2.setHeight(2.00);

  Person[] people={person1,person2};
  for (Person person: people){
      System.out.println("Name: " + person.getNamePerson()+
              "\n Age: " + person.getAge()+
              "\n Hieght: "+ person.getHeight());
  }

  School school1 = new School();
  school1.setNameSchool("Ozgorush");
  school1.setAddress("Berki suu");
  school1.setRoom(11);

  School school2 = new School();
  school2.setNameSchool("Katrang");
  school2.setAddress("Katrang");
  school2.setRoom(9);

  School[] schools={school1,school2};
  for (School school :schools){
      System.out.println("Name School: "+school.getNameSchool()+
              "\n Address: "+school.getAddress()+
              "\n Room: "+ school.getRoom());
  }
  Univirsity univirsity1 = new Univirsity();
  univirsity1.setNameUnivisity("Islam");
  univirsity1.setFakultet("Filolog");
  univirsity1.setCours(3);

  Univirsity univirsity2= new Univirsity();
  univirsity2.setNameUnivisity("PeakSoft");
  univirsity2.setFakultet("Java");
  univirsity2.setCours(22);

  Univirsity[] univirsities = {univirsity1,univirsity2};

  for (Univirsity univirsity : univirsities){
      System.out.println("Name Univirsiti:  "+univirsity.getNameUnivisity()+
              "\n Fakultet: "+univirsity.getFakultet()+
              "\n Cours: "+univirsity.getCorse() );

  }

  Car car1 = new Car();
  car1.setNameCar("Hunday Sanata");
  car1.setColor("Series");
  car1.setPrice(850000);
  car1.setVolume(2.0);

    Car car2 = new Car();
    car2.setNameCar("Toyta");
    car2.setColor("Black");
    car2.setPrice(860000);
    car2.setVolume(2.2);

  Car[] cars = {car1,car2};
  for (Car car : cars){
      System.out.println("model Car: "+car.getNameCar()+
              "\n Colour: "+car.getColor()+
              "\n Price: "+ car.getPrice()+
              "\n Volume: "+ car.getVolume());
  }


}

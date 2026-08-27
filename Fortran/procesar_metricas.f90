program calculate_metrics
    implicit none

    type :: StationData
        character(len=20) :: name
        integer :: count
        real :: tempSum, tempMax, tempMin
        real :: precipTotal
        real :: windSum, windMax
        real :: batterySum
    end type

    type(StationData), dimension(100) :: stations
    integer :: numStations, i, j, ioStatus
    logical :: found
    character(len=100) :: headerLine

    integer :: stationId
    character(len=20) :: station
    real :: temp, precip, wind, battery

    numStations = 0

    open(unit=10, file='datos_limpios.csv', status='old', action='read', iostat=ioStatus)
    if (ioStatus /= 0) then
        print *, "ERROR: No se pudo abrir datos_limpios.csv"
        stop
    end if

    read(10, '(A)') headerLine

    do
        read(10, *, iostat=ioStatus) stationId, station, temp, precip, wind, battery

        if (ioStatus /= 0) exit

        found = .false.
        do j = 1, numStations
            if (trim(stations(j)%name) == trim(station)) then
                found = .true.
                exit
            end if
        end do

        if (.not. found) then
            numStations = numStations + 1
            stations(numStations)%name = station
            stations(numStations)%count = 0
            stations(numStations)%tempSum = 0.0
            stations(numStations)%tempMax = -999.0
            stations(numStations)%tempMin = 999.0
            stations(numStations)%precipTotal = 0.0
            stations(numStations)%windSum = 0.0
            stations(numStations)%windMax = -999.0
            stations(numStations)%batterySum = 0.0
            j = numStations
        end if

        stations(j)%count = stations(j)%count + 1

        stations(j)%tempSum = stations(j)%tempSum + temp
        if (temp > stations(j)%tempMax) stations(j)%tempMax = temp
        if (temp < stations(j)%tempMin) stations(j)%tempMin = temp

        stations(j)%precipTotal = stations(j)%precipTotal + precip

        stations(j)%windSum = stations(j)%windSum + wind
        if (wind > stations(j)%windMax) stations(j)%windMax = wind

        stations(j)%batterySum = stations(j)%batterySum + battery

    end do

    close(10)

    open(unit=20, file='..\java\PolyFlowJava\metricas.csv', status='replace', action='write')

    write(20, '(A)') 'ESTACION,CANTIDAD,TEMP_PROM,TEMP_MAX,TEMP_MIN,PRECIP_TOTAL,VIENTO_PROM,VIENTO_MAX,BATERIA_PROM'

    do i = 1, numStations
        write(20, '(A, ",", I2, ",", F6.2, ",", F6.2, ",", F6.2, ",", F8.2, ",", F6.2, ",", F6.2, ",", F6.2)') &
            trim(stations(i)%name), &
            stations(i)%count, &
            stations(i)%tempSum / stations(i)%count, &
            stations(i)%tempMax, &
            stations(i)%tempMin, &
            stations(i)%precipTotal, &
            stations(i)%windSum / stations(i)%count, &
            stations(i)%windMax, &
            stations(i)%batterySum / stations(i)%count
    end do

    close(20)

    print *, " "
    print *, "FORTRAN: Procesamiento numérico completado."
    print *, " "

end program calculate_metrics
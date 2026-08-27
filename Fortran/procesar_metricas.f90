program calcular_metricas
    implicit none

    type :: EstacionData
        character(len=20) :: nombre
        integer :: cantidad
        real :: temp_sum, temp_max, temp_min
        real :: precip_total
        real :: viento_sum, viento_max
        real :: bateria_sum
    end type

    type(EstacionData), dimension(100) :: estaciones
    integer :: num_estaciones, i, j, io_status
    logical :: encontrada
    character(len=100) :: linea_encabezado

    integer :: id
    character(len=20) :: estacion
    real :: temp, precip, viento, bateria

    num_estaciones = 0

    open(unit=10, file='datos_limpios.csv', status='old', action='read', iostat=io_status)
    if (io_status /= 0) then
        print *, "ERROR: No se pudo abrir datos_limpios.csv"
        stop
    end if

    read(10, '(A)') linea_encabezado

    do
        read(10, *, iostat=io_status) id, estacion, temp, precip, viento, bateria

        if (io_status /= 0) exit

        encontrada = .false.
        do j = 1, num_estaciones
            if (trim(estaciones(j)%nombre) == trim(estacion)) then
                encontrada = .true.
                exit
            end if
        end do

        if (.not. encontrada) then
            num_estaciones = num_estaciones + 1
            estaciones(num_estaciones)%nombre = estacion
            estaciones(num_estaciones)%cantidad = 0
            estaciones(num_estaciones)%temp_sum = 0.0
            estaciones(num_estaciones)%temp_max = -999.0
            estaciones(num_estaciones)%temp_min = 999.0
            estaciones(num_estaciones)%precip_total = 0.0
            estaciones(num_estaciones)%viento_sum = 0.0
            estaciones(num_estaciones)%viento_max = -999.0
            estaciones(num_estaciones)%bateria_sum = 0.0
            j = num_estaciones
        end if

        estaciones(j)%cantidad = estaciones(j)%cantidad + 1

        estaciones(j)%temp_sum = estaciones(j)%temp_sum + temp
        if (temp > estaciones(j)%temp_max) estaciones(j)%temp_max = temp
        if (temp < estaciones(j)%temp_min) estaciones(j)%temp_min = temp

        estaciones(j)%precip_total = estaciones(j)%precip_total + precip

        estaciones(j)%viento_sum = estaciones(j)%viento_sum + viento
        if (viento > estaciones(j)%viento_max) estaciones(j)%viento_max = viento

        estaciones(j)%bateria_sum = estaciones(j)%bateria_sum + bateria

    end do

    close(10)

    open(unit=20, file='..\java\PolyFlowJava\metricas.csv', status='replace', action='write')

    write(20, '(A)') 'ESTACION,CANTIDAD,TEMP_PROM,TEMP_MAX,TEMP_MIN,PRECIP_TOTAL,VIENTO_PROM,VIENTO_MAX,BATERIA_PROM'

    do i = 1, num_estaciones
        write(20, '(A, ",", I2, ",", F6.2, ",", F6.2, ",", F6.2, ",", F8.2, ",", F6.2, ",", F6.2, ",", F6.2)') &
            trim(estaciones(i)%nombre), &
            estaciones(i)%cantidad, &
            estaciones(i)%temp_sum / estaciones(i)%cantidad, &
            estaciones(i)%temp_max, &
            estaciones(i)%temp_min, &
            estaciones(i)%precip_total, &
            estaciones(i)%viento_sum / estaciones(i)%cantidad, &
            estaciones(i)%viento_max, &
            estaciones(i)%bateria_sum / estaciones(i)%cantidad
    end do

    close(20)

    print *, "========================================="
    print *, "FORTRAN: Procesamiento numérico completado."
    print *, "========================================="

end program calcular_metricas